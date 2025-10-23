package com.learning.service;

import com.learning.pojo.Dept;

import java.util.List;

public interface DeptService {

    List<Dept> list();

    void delete(Long id);

    void add(Dept dept);

    Dept get(Long id);

    void update(Dept dept);
}
