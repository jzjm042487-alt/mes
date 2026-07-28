package com.yuejun.springboot.server.serviceimpl;

;
import com.yuejun.springboot.bean.Employee;
import com.yuejun.springboot.mapper.EmployeeMapper;
import com.yuejun.springboot.server.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author fgm
 * @create 2023-03-22 11:50
 */
@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeMapper employeemapper;

    @Override
    public Employee getEmpById(Integer id) {
        return employeemapper.getEmpById(id);
    }

    @Override
    public void insertEmployee(Employee employee) {
        employeemapper.insertEmp(employee);
    }
}
