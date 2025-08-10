package com.example.royale_air_maroc.services;

import com.example.royale_air_maroc.domain.entity.Employee;
import com.example.royale_air_maroc.dto.Employee.EmployeeRequest;
import com.example.royale_air_maroc.dto.Employee.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse getEmployee(String mat);
    List<EmployeeResponse> getAllEmployeesByCompanyName(String companyName);
    EmployeeResponse addNewEmployee(EmployeeRequest employee);
    EmployeeResponse updateEmployee(String EmployeeMat,EmployeeRequest employee);
    boolean deleteEmployee(String EmployeeMat);
}
