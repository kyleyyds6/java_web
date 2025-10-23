package com.learning.springboot01.controller;

import com.learning.springboot01.pojo.Emp;
import com.learning.springboot01.pojo.Result;
import com.learning.springboot01.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 员工控制器
 * 负责处理员工相关的HTTP请求
 */
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;

    /**
     * 获取所有员工信息
     * @return 包含员工列表的统一响应结果
     */
    @GetMapping("/emps")
    public Result getEmps() {
        try {
            List<Emp> emps = empService.getAllEmps();
            return Result.success(emps);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取员工信息失败：" + e.getMessage());
        }
    }
}