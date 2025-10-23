package com.learning.springboot01.dao.impl;

import com.learning.springboot01.dao.EmpDao;
import com.learning.springboot01.pojo.Emp;
import com.learning.springboot01.utils.XmlParser;
import org.dom4j.DocumentException;
import org.springframework.stereotype.Repository;

import java.io.InputStream;
import java.util.List;

/**
 * 员工数据访问层实现类
 * 负责从XML文件中获取员工数据
 */
@Repository
public class EmpDaoImpl implements EmpDao {

    @Override
    public List<Emp> findAll() {
        try {
            InputStream inputStream = getClass().getClassLoader().getResourceAsStream("emps.xml");
            if (inputStream == null) {
                throw new RuntimeException("无法找到emps.xml文件");
            }
            return XmlParser.parse(inputStream);
        } catch (DocumentException e) {
            throw new RuntimeException("解析XML文件失败", e);
        }
    }
}