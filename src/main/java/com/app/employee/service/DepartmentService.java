package com.app.employee.service;

import com.app.employee.dto.DepartmentRequestDto;
import com.app.employee.model.Department;

import java.util.List;

public interface DepartmentService {

    String createDepartment(DepartmentRequestDto department);

    List<Department> findAllDepartment();

    String updateDepartment(Long id, String name, String description);

    String deleteDepartment(Long id);
}

