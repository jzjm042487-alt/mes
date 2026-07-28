package com.yuejun.springboot.controller;

import com.yuejun.springboot.bean.Department;
import com.yuejun.springboot.server.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DeptController {

    @Autowired
    private DeptService deptservice;

    /**
     * 部门查询
     * @param id
     * @return
     */
    @GetMapping("/dept/{id}")
    public Department getDepartment(@PathVariable("id") Integer id){
        return deptservice.getDeptById(id);
    }

    /**
     * 部门新增
     * @param department
     * @return
     */
    @GetMapping("/dept/add")
    public Department insertDept(@RequestBody Department department){
        deptservice.insertDept(department);
        return department;
    }

}
