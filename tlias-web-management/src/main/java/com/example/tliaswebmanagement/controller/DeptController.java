package com.example.tliaswebmanagement.controller;

import com.example.tliaswebmanagement.anno.Log;
import com.example.tliaswebmanagement.pojo.Dept;
import com.example.tliaswebmanagement.pojo.Result;
import com.example.tliaswebmanagement.service.DeptService;
import com.example.tliaswebmanagement.service.impl.DeptServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/depts")
public class DeptController {
    //private static Logger log = LoggerFactory.getLogger(DeptController.class);
    @Autowired
    private DeptService deptService;

    //    @RequestMapping(value = "/dept",method = RequestMethod.GET)
    @GetMapping
    public Result getDept() {
        log.info("查询全部部门数据");
        List<Dept> deptList = deptService.list();
        return Result.success(deptList);
    }

    //删除部门
    @Log
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        log.info("根据id删除部门：{}", id);
        deptService.delete(id);
        return Result.success();
    }

    @Log
    @PostMapping
    public Result add(@RequestBody Dept dept){
        log.info("新增部门");
        deptService.add(dept);
        return Result.success();
    }

    @GetMapping("{id}")
    public Result getDeptById(@PathVariable Integer id){
        log.info("根据id查询部门");
        Dept deptById = deptService.getDeptById(id);
        return Result.success(deptById);
    }

    @Log
    @PutMapping
    public Result updateDeptById(@RequestBody Dept dept){
        log.info("根据id修改部门名称");
        deptService.updateDeptById(dept);
        return Result.success();
    }
}
