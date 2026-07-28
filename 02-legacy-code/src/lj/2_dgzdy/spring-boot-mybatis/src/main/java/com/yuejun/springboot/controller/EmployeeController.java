package com.yuejun.springboot.controller;

import com.yuejun.springboot.bean.Employee;
import com.yuejun.springboot.server.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author fgm
 * @create 2023-03-22 11:49
 */
@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeservice;


    /**
     * 员工查看
     * @param id
     * @return
     */
    @GetMapping("/emp/{id}")
    public Employee getEmp(@PathVariable("id") Integer id){
       return employeeservice.getEmpById(id);
    }

    /**
     * 员工新增
     * @param
     * @return
     */
    @GetMapping("/emp/add")
    public Employee insertDept(@RequestBody Employee employee){
        employeeservice.insertEmployee(employee);
        return employee;
    }

}
