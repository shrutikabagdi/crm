package com.app.employee.service;


import com.app.employee.dto.EmployeeCreateDto;
import com.app.employee.model.Employee;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface EmployeeService {

    String addEmployee(EmployeeCreateDto employeeCreateDTO);

    String assignProject(Long projectId, Long employeeId, boolean isManager);

    List<Employee> getAll();

    Employee assignDepartment(Long empId, Long deptId);
}


