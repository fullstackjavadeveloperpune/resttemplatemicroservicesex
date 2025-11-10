package com.fullstack.service;

import com.fullstack.entity.Employee;
import com.fullstack.repository.EmployeeRepository;
import com.fullstack.vo.Department;
import com.fullstack.vo.ResponseVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class EmployeeService implements IEmployeeService {

    private final EmployeeRepository employeeRepository;

    private final RestTemplate restTemplate;


    @Override
    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public ResponseVO findById(long empId) {

        ResponseVO responseVO = new ResponseVO();

        Employee employee = employeeRepository.findByEmpId(empId);
        responseVO.setEmployee(employee);

        Department department = restTemplate.getForObject("http://DepartmentService:9191/departments/findbyid/" + employee.getDeptId(), Department.class);

        responseVO.setDepartment(department);

        return responseVO;
    }
}
