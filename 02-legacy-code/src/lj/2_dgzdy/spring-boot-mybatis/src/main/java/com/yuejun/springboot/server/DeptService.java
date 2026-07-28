package com.yuejun.springboot.server;

import com.yuejun.springboot.bean.Department;

;

/**
 * @author fgm
 * @create 2023-03-22 11:43
 */
public interface DeptService {

    Department getDeptById(Integer id);

    void insertDept(Department department);


}
