package com.fullstack.controller;

import com.fullstack.EmployeeServiceApplication;
import com.fullstack.entity.Employee;
import com.fullstack.service.IEmployeeService;
import com.fullstack.vo.ResponseVO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final IEmployeeService employeeService;

    @PostMapping("/save")
    public ResponseEntity<Employee> save(@RequestBody Employee employee) {
        return new ResponseEntity<>(employeeService.save(employee), HttpStatus.CREATED);
    }

    @GetMapping("/findbyid/{empId}")
    public ResponseEntity<ResponseVO> findById(@PathVariable long empId) {
        return new ResponseEntity<>(employeeService.findById(empId), HttpStatus.OK);
    }
}
