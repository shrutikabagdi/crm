package com.app.employee.service.Impl;

import com.app.employee.dto.EmployeeCreateDto;
import com.app.employee.model.Department;
import com.app.employee.model.Employee;
import com.app.employee.model.Project;
import com.app.employee.model.User;
import com.app.employee.repository.DepartmentRepository;
import com.app.employee.repository.EmployeeRepository;
import com.app.employee.repository.ProjectRepository;
import com.app.employee.repository.UserRepository;
import com.app.employee.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;
    @Autowired
    UserRepository userRepository;
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    ProjectRepository projectRepository;
    @Autowired
    DepartmentRepository departmentRepository;


    @Override
    public String addEmployee(EmployeeCreateDto employeeCreateDTO) {
        if(employeeRepository.existsByEmail(employeeCreateDTO.getEmail())){
            return "Fail to add, employee already exist with this email";
        }
        User user = new User();
        user.setUsername(employeeCreateDTO.getUsername());
        user.setPassword(passwordEncoder.encode(employeeCreateDTO.getPassword()));
        user.setRole(employeeCreateDTO.getRole());
        userRepository.save(user);
        Employee employee = new Employee();
        employee.setName(employeeCreateDTO.getName());
        employee.setEmail(employeeCreateDTO.getEmail());
        employee.setPhone(employeeCreateDTO.getPhone());
        employee.setStatus(employeeCreateDTO.getStatus());
        employee.setDesignation(employeeCreateDTO.getDesignation());
        employee.setSalary(employeeCreateDTO.getSalary());
        employee.setJoiningDate(employeeCreateDTO.getJoiningDate());
        employee.setUser(user);
        employeeRepository.save(employee);
        return "Employee created Successfully";
    }

    @Override
    public String assignProject(Long projectId, Long employeeId, boolean isManger) {
        Project project = projectRepository.findById(projectId).orElse(null);
        Employee employee = employeeRepository.findById(employeeId).orElse(null);

        if (project == null || employee == null){
            return "Fail to assign";
        }

        if (isManger){
            project.setManager(employee);
        }

        employee.getProjects().add(project);
        employeeRepository.save(employee);

        return "Assigned successfully";
    }


    @Override
    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    public Employee getEmployee(Long id){
        return employeeRepository.findById(id).orElse(null);
    }

    public Employee assignDepartment(Long empId, Long deptId){
        Employee emp = employeeRepository.findById(empId).orElseThrow(() -> new RuntimeException("Employee ID is incorrect"));
        Department dept = departmentRepository.findById(deptId).orElseThrow(()-> new RuntimeException("Department ID is incorrect"));
        emp.setDepartment(dept);
        employeeRepository.save(emp);
        return emp;
    }
}



