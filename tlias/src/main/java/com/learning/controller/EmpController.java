package com.learning.controller;

import com.learning.pojo.Emp;
import com.learning.pojo.Result;
import com.learning.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;

    @GetMapping
    public Result list() {
        log.info("查询全部员工");
        List<Emp> empList = empService.list();
        return Result.success(empList);
    }

    @PostMapping
    public Result add(@RequestBody Emp emp) {
        log.info("添加员工，参数：{}", emp);
        empService.add(emp);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result get(@PathVariable Long id) {
        log.info("查询员工，id：{}", id);
        Emp emp = empService.get(id);
        return Result.success(emp);
    }

    @PutMapping("/{id}")
    public Result update(@PathVariable Long id, @RequestBody Emp emp) {
        log.info("修改员工，id: {}, 参数：{}", id, emp);
        emp.setId(id);
        empService.update(emp);
        return Result.success();
    }

    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Long> ids) {
        log.info("删除员工，ids：{}", ids);
        empService.delete(ids);
        return Result.success();
    }
}
