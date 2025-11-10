package com.fullstack.service;

import com.fullstack.entity.Employee;
import com.fullstack.vo.ResponseVO;

public interface IEmployeeService {

    Employee save(Employee employee);


    ResponseVO findById(long empId);
}
