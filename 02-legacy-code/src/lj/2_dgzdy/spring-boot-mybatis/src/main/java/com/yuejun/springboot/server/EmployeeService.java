package com.yuejun.springboot.server;

import com.yuejun.springboot.bean.Employee;

;

/**
 * @author fgm
 * @create 2023-03-22 11:49
 */
public interface EmployeeService {


    Employee getEmpById(Integer id);

    void insertEmployee(Employee employee);
}
