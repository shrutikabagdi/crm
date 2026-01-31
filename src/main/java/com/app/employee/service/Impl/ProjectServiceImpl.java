package com.app.employee.service.Impl;

import com.app.employee.dto.ProjectCreateDto;
import com.app.employee.model.Employee;
import com.app.employee.model.Project;
import com.app.employee.repository.ProjectRepository;
import com.app.employee.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    ProjectRepository projectRepository;

    @Autowired
    EmployeeServiceImpl employeeService;

    @Override
    public Project createProject(ProjectCreateDto projectCreateDTO) {
        if (projectRepository.existsByName(projectCreateDTO.getName())){
            throw new RuntimeException("Project name must not be duplicate");
        }

        Project project = new Project();
        project.setName(projectCreateDTO.getName());
        project.setDescription(projectCreateDTO.getDescription());
        project.setStatus(projectCreateDTO.getStatus());
        project.setStartDate(projectCreateDTO.getStartDate());
        project.setEndDate(projectCreateDTO.getEndDate());

        return projectRepository.save(project);
    }

    @Override
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Override
    public String assignManger(Long id, int managerId) {

        Employee employee = employeeService.getEmployee((long) managerId);
        Project project = projectRepository.findById(id).orElse(null);

        if (employee == null || project == null){
            throw new RuntimeException("Something went wrong, manager or project not found");
        }

        project.setManager(employee);
        projectRepository.save(project);

        return "Successfully assign";
    }

}
