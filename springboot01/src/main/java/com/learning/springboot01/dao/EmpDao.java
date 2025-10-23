package com.learning.springboot01.dao;

import com.learning.springboot01.pojo.Emp;
import java.util.List;

/**
 * 员工数据访问层接口
 * 负责员工数据的获取和操作
 */
public interface EmpDao {
    
    /**
     * 获取所有员工信息
     * @return 员工列表
     */
    List<Emp> findAll();
}