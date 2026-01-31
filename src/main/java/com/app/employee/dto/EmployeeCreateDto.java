package com.app.employee.dto;

import com.app.employee.Enums.EmployeeStatus;
import com.app.employee.Enums.Role;
import lombok.Data;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;

@Data
public class EmployeeCreateDto {
    private String name;
    private String email;
    private String phone;
    private String designation;
    private EmployeeStatus status;
    private LocalDate joiningDate;
    private BigDecimal salary;
    private String username;
    private String password;
    private Role role;
}
