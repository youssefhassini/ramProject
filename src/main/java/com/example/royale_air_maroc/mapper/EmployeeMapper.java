package com.example.royale_air_maroc.mapper;

import com.example.royale_air_maroc.domain.entity.Company;
import com.example.royale_air_maroc.domain.entity.Employee;
import com.example.royale_air_maroc.dto.Employee.EmployeeRequest;
import com.example.royale_air_maroc.dto.Employee.EmployeeResponse;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EmployeeMapper {

    // ✅ Map Entity → Response DTO
    public static EmployeeResponse toResponse(Employee employee) {
        if (employee == null) {
            return null;
        }
        return EmployeeResponse.builder()
                .name(employee.getFirstName())
                .lastName(employee.getLastName())
                .mat(employee.getEmployeeNumber())
                .CompanyName(employee.getCompany() != null ? employee.getCompany().getName() : null)
                .build();
    }

    // ✅ Map Request DTO → Entity
    public static Employee toEmployee(EmployeeRequest request, Company company) {
        if (request == null) {
            return null;
        }
        Employee employee = new Employee();
        employee.setFirstName(request.name());
        employee.setLastName(request.lastname());
        employee.setEmployeeNumber(request.mat());
        employee.setCompany(company);

        return employee;

    }

    // ✅ Map List<Entity> → List<Response DTO>
    public static List<EmployeeResponse> toResponseList(List<Employee> employees) {
        if (employees == null) {
            return List.of();
        }
        return employees.stream()
                .map(EmployeeMapper::toResponse)
                .collect(Collectors.toList());
    }
}