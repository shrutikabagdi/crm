package com.app.employee.repository;

import com.app.employee.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    public boolean existsByName(String name);
}
