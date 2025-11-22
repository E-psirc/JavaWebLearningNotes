package com.example.tliaswebmanagement.service;

import com.example.tliaswebmanagement.pojo.Dept;

import java.util.List;

public interface DeptService {

    //查询全部部门数据
    List<Dept> list();

    void delete(Integer id);

    void add(Dept dept);

    void update(Integer id);

    Dept getDeptById(Integer id);

    void updateDeptById(Dept dept);
}
