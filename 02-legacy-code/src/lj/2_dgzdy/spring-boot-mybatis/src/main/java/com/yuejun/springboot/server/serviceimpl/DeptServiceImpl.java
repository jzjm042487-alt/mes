package com.yuejun.springboot.server.serviceimpl;

;
import com.yuejun.springboot.bean.Department;
import com.yuejun.springboot.mapper.DepartmentMapper;
import com.yuejun.springboot.server.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author fgm
 * @create 2023-03-22 11:43
 */
@Service
public class DeptServiceImpl implements DeptService {

    @Autowired
    private DepartmentMapper departmentmapper;

    @Override
    public Department getDeptById(Integer id) {
        return departmentmapper.getDeptById(id);
    }

    @Override
    public void insertDept(Department department) {
        departmentmapper.insertDept(department);
    }
}
