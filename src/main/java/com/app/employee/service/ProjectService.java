package com.app.employee.service;

import com.app.employee.dto.ProjectCreateDto;
import com.app.employee.model.Project;

import java.util.List;

public interface ProjectService {
    public Project createProject(ProjectCreateDto projectCreateDTO);
    public List<Project> getAllProjects();
    public String assignManger(Long id, int managerId);
}
