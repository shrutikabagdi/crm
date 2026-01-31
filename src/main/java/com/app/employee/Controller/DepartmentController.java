package com.app.employee.Controller;

import com.app.employee.dto.DepartmentRequestDto;
import com.app.employee.model.Department;
import com.app.employee.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping
public class DepartmentController {

    @Autowired
    private DepartmentService service;

    @PostMapping("/admin/departments")
    public String addDepartment(@RequestBody DepartmentRequestDto department) {
        return service.createDepartment(department);
    }

    @GetMapping("/hr/departments")
    public List<Department> getAllDepartment() {
        return service.findAllDepartment();
    }

    @PutMapping("/admin/departments/{id}")
    public String updateDepartment(
            @PathVariable Long id,
            @RequestParam String name,
            @RequestParam String description) {

        return service.updateDepartment(id, name, description);
    }

    @DeleteMapping("/admin/departments/{id}")
    public String deleteDepartment(@PathVariable Long id) {
        return service.deleteDepartment(id);
    }
}











