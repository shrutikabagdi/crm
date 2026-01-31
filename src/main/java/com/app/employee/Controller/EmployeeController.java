package com.app.employee.Controller;

import com.app.employee.dto.EmployeeCreateDto;
import com.app.employee.model.Employee;
import com.app.employee.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping("/admin/employee")
    public ResponseEntity<String> createEmployee(
            @RequestBody EmployeeCreateDto employeeCreateDTO) {

        return ResponseEntity.ok(service.addEmployee(employeeCreateDTO));
    }

    @PutMapping("/assign/{projectId}/{employeeId}")
    public ResponseEntity<String> assignProject(
            @PathVariable Long projectId,
            @PathVariable Long employeeId,
            @RequestParam boolean isManager) {

        return ResponseEntity.ok(
                service.assignProject(projectId, employeeId, isManager)
        );
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
}
