package com.example.royale_air_maroc.mapper;


import com.example.royale_air_maroc.domain.entity.Company;
import com.example.royale_air_maroc.domain.entity.Employee;
import com.example.royale_air_maroc.dto.Company.CompanyRequest;
import com.example.royale_air_maroc.dto.Company.RequestCompany;
import com.example.royale_air_maroc.repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@AllArgsConstructor
public class CompanyMapper {

    private static EmployeeRepository employeeRepository;

    public static RequestCompany toResponse(Company company) {
        return RequestCompany
                .builder()
                .name(company.getName())
                .employees(company.getEmployees().stream().map(Employee::getEmployeeNumber).toList())
                .build();
    }

    public static Company toCompany(CompanyRequest companyRequest) {
        return Company
                .builder()
                .name(companyRequest.name())
                .employees(companyRequest
                        .employeeMat()
                        .stream()
                        .map(emp -> {
                            Employee byEmployeeNumber = employeeRepository.findByEmployeeNumber(emp);
                            Employee employee = new Employee();
                            employee.setCompany(byEmployeeNumber.getCompany());
                            employee.setRole(byEmployeeNumber.getRole());
                            employee.setNotifications(byEmployeeNumber.getNotifications());
                            employee.setEmployeeNumber(emp);
                            employee.setIsDeleted(false);
                            return employee;
                        }).collect(Collectors.toList())
                )
                .build();
    }


}
