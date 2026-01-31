package com.app.employee.service.Impl;

import com.app.employee.dto.DepartmentRequestDto;
import com.app.employee.model.Department;
import com.app.employee.repository.DepartmentRepository;
import com.app.employee.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public String createDepartment(DepartmentRequestDto dto) {
        Department department = new Department();
        department.setName(dto.getName());
        department.setDescription(dto.getDescription());
        department.setCreatedAt(LocalDateTime.now());

        departmentRepository.save(department);
        return "Department added successfully";
    }

    @Override
    public List<Department> findAllDepartment() {
        return departmentRepository.findAll();
    }

    @Override
    public String updateDepartment(Long id, String name, String description) {
        Department department = departmentRepository.findById(id).orElse(null);
        if (department != null) {
            department.setName(name);
            department.setDescription(description);
            departmentRepository.save(department);
            return "Department updated successfully";
        }
        return "Department not found";
    }

    @Override
    public String deleteDepartment(Long id) {
        if (departmentRepository.existsById(id)) {
            departmentRepository.deleteById(id);
            return "Department deleted successfully";
        }
        return "Department not found";
    }
}
