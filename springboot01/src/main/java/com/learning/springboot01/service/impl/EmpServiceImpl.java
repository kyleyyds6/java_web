package com.learning.springboot01.service.impl;

import com.learning.springboot01.dao.EmpDao;
import com.learning.springboot01.pojo.Emp;
import com.learning.springboot01.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 员工业务层实现类
 * 负责员工相关的业务逻辑处理，包括数字转文字
 */
@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpDao empDao;
    
    // 年龄数字转文字映射表
    private static final Map<Integer, String> AGE_MAP = new HashMap<>();
    
    // 性别映射表
    private static final Map<String, String> GENDER_MAP = new HashMap<>();
    
    static {
        // 初始化年龄映射（支持1-99岁的中文表示）
        initAgeMap();
        
        // 初始化性别映射
        GENDER_MAP.put("male", "男");
        GENDER_MAP.put("female", "女");
        GENDER_MAP.put("1", "男");
        GENDER_MAP.put("0", "女");
    }
    
    /**
     * 初始化年龄数字转文字映射
     */
    private static void initAgeMap() {
        String[] units = {"", "十", "二十", "三十", "四十", "五十", "六十", "七十", "八十", "九十"};
        String[] numbers = {"", "一", "二", "三", "四", "五", "六", "七", "八", "九"};
        
        // 1-9岁
        for (int i = 1; i <= 9; i++) {
            AGE_MAP.put(i, numbers[i]);
        }
        
        // 10-99岁
        for (int i = 10; i <= 99; i++) {
            int tens = i / 10;
            int ones = i % 10;
            
            if (i == 10) {
                AGE_MAP.put(i, "十");
            } else if (ones == 0) {
                AGE_MAP.put(i, units[tens]);
            } else {
                String ageText = units[tens];
                if (tens == 1) {
                    ageText = "十" + numbers[ones];
                } else {
                    ageText = units[tens] + numbers[ones];
                }
                AGE_MAP.put(i, ageText);
            }
        }
    }
    
    @Override
    public List<Emp> getAllEmps() {
        List<Emp> emps = empDao.findAll();
        
        // 对每个员工进行数字转文字处理
        for (Emp emp : emps) {
            processEmpData(emp);
        }
        
        return emps;
    }
    
    /**
     * 处理员工数据，进行数字转文字转换
     * @param emp 员工对象
     */
    private void processEmpData(Emp emp) {
        // 处理年龄：数字转中文
        if (emp.getAge() != null) {
            String ageText = convertAgeToText(emp.getAge());
            emp.setAgeText(ageText);
        }
        
        // 处理性别：英文转中文，保留原始值并设置文字表示
        if (emp.getGender() != null) {
            String genderText = convertGenderToText(emp.getGender());
            emp.setGenderText(genderText);
        }
    }
    
    /**
     * 将年龄数字转换为中文
     * @param age 年龄数字
     * @return 中文年龄表示
     */
    private String convertAgeToText(Integer age) {
        if (age == null || age < 1 || age > 99) {
            return age != null ? age.toString() : "未知";
        }
        
        return AGE_MAP.getOrDefault(age, age.toString()) + "岁";
    }
    
    /**
     * 将性别转换为中文
     * @param gender 性别（英文或数字）
     * @return 中文性别表示
     */
    private String convertGenderToText(String gender) {
        if (gender == null) {
            return "未知";
        }
        
        return GENDER_MAP.getOrDefault(gender.toLowerCase(), gender);
    }
}