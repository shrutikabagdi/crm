package com.app.employee.Controller;

import com.app.employee.dto.ProjectCreateDto;
import com.app.employee.model.Project;
import com.app.employee.service.Impl.ProjectServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class ProjectController {

    @Autowired
    ProjectServiceImpl projectService;

    @PostMapping("/manger/Projects")
    ResponseEntity<Project> addProject(@RequestBody ProjectCreateDto projectCreateDTO){
        try{
            return new ResponseEntity<>(projectService.createProject(projectCreateDTO), HttpStatus.OK);
        }catch (Exception e){
            System.out.println(e);
            return ResponseEntity.badRequest().build();
        }
    }

    @PreAuthorize("hasAnyRole('EMPLOYEE', 'ADMIN')")
    @GetMapping("/manger/projects")
    ResponseEntity<List<Project>> findAll(){
        try{
            return new ResponseEntity<>(projectService.getAllProjects(), HttpStatus.OK);
        }catch (Exception e){
            System.out.println(e);
            return ResponseEntity.badRequest().build();
        }
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @PostMapping("/manager/project/{id}/assign")
    ResponseEntity<String> assignManager(
            @PathVariable("id") Long projectId,   // ✅ FIXED
            @RequestParam int managerId) {       // ✅ FIXED
        try{
            return new ResponseEntity<>(
                    projectService.assignManger(projectId, managerId),
                    HttpStatus.OK
            );
        }catch (Exception e){
            System.out.println(e);
            return ResponseEntity.badRequest().build();
        }
    }
}
