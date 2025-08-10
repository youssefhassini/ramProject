package com.example.royale_air_maroc.service;

import com.example.royale_air_maroc.domain.entity.Employee;
import com.example.royale_air_maroc.dto.Employee.EmployeeRequest;
import com.example.royale_air_maroc.dto.Employee.EmployeeResponse;
import com.example.royale_air_maroc.mapper.EmployeeMapper;
import com.example.royale_air_maroc.repository.CompanyRepository;
import com.example.royale_air_maroc.repository.EmployeeRepository;
import com.example.royale_air_maroc.services.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class EmployeeServiceImpl implements EmployeeService {

    EmployeeRepository employeeRepository;
    CompanyRepository companyRepository;

    @Override
    public EmployeeResponse getEmployee(String mat) {
        if (mat == null){
            return null;
        }
        return EmployeeMapper.toResponse(employeeRepository.findByEmployeeNumber(mat));
    }

    @Override
    public List<EmployeeResponse> getAllEmployeesByCompanyName(String companyName) {
        if (companyName == null){
            return null;
        }

        return EmployeeMapper.toResponseList(employeeRepository.findByCompany_Name(companyName));
    }

    @Override
    public EmployeeResponse addNewEmployee(EmployeeRequest employee) {
        if (employee == null) {
            return null;
        }
        boolean employeeExsit = employeeRepository.existsEmployeeByEmployeeNumber(employee.mat());
        if (employeeExsit) {
            return null;
        }

        Employee employee1 = Employee.builder()
                .employeeNumber(employee.mat())
                .company(companyRepository.findByNameIgnoreCase(employee.companyName()))
                .firstName(employee.name())
                .lastName(employee.lastname())
                .build();

        employeeRepository.save(employee1);

        return EmployeeMapper.toResponse(employee1);
    }

    @Override
    public EmployeeResponse updateEmployee(String EmployeeMat, EmployeeRequest employee) {
        if (employee == null) {
            return null;
        }
        Employee employeeExsit = employeeRepository.findByEmployeeNumber(employee.mat());
        if (employeeExsit == null) {
            return null;
        }
        employeeExsit.setFirstName(employee.name());
        employeeExsit.setLastName(employee.lastname());
        employeeExsit.setCompany(companyRepository.findByNameIgnoreCase(employee.companyName()));
        employeeExsit.setEmployeeNumber(employee.mat());
        employeeRepository.save(employeeExsit);
        return EmployeeMapper.toResponse(employeeExsit);
    }

    @Override
    public boolean deleteEmployee(String EmployeeMat) {
        return employeeRepository.existsEmployeeByEmployeeNumber(EmployeeMat);
    }
}


