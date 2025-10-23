package com.learning.springboot01.service;

import com.learning.springboot01.pojo.Emp;
import java.util.List;

/**
 * 员工业务层接口
 * 负责员工相关的业务逻辑处理
 */
public interface EmpService {
    
    /**
     * 获取所有员工信息
     * 包含数字转文字的业务处理
     * @return 员工列表
     */
    List<Emp> getAllEmps();
}