package com.learning.service;

import com.learning.pojo.Emp;

import java.util.List;

public interface EmpService {
    List<Emp> list();

    void add(Emp emp);

    Emp get(Long id);

    void update(Emp emp);

    void delete(List<Long> ids);
}
