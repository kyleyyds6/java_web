package com.learning.controller;

import com.learning.pojo.Dept;
import com.learning.pojo.Result;
import com.learning.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/depts")
public class DeptController {

    @Autowired
    private DeptService deptService;
    //private static Logger log = LoggerFactory.getLogger(DeptController.class);

    //@RequestMapping(value = "/depts",method = RequestMethod.GET)
    @GetMapping
    public Result list() {
        log.info("查询全部部门");
        List<Dept> deptList = deptService.list();
        return Result.success(deptList);
    }


    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        log.info("删除部门，id：{}", id);
        deptService.delete(id);
        return Result.success();
    }

    @PostMapping
    public Result add(@RequestBody Dept dept) {
        log.info("添加部门，参数：{}", dept);
        deptService.add(dept);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result get(@PathVariable Long id) {
        log.info("查询部门，id：{}", id);
        Dept dept = deptService.get(id);
        return Result.success(dept);
    }

    @PutMapping("/{id}")
    public Result update(@PathVariable Long id, @RequestBody Dept dept) {
        log.info("修改部门，id: {}, 参数：{}", id, dept);
        dept.setId(id);
        deptService.update(dept);
        return Result.success();
    }

}
