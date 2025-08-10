package com.example.royale_air_maroc.service;

import com.example.royale_air_maroc.domain.entity.Company;
import com.example.royale_air_maroc.domain.entity.Employee;
import com.example.royale_air_maroc.dto.Company.RequestCompany;
import com.example.royale_air_maroc.dto.Company.CompanyRequest;
import com.example.royale_air_maroc.mapper.CompanyMapper;
import com.example.royale_air_maroc.repository.CompanyRepository;
import com.example.royale_air_maroc.repository.EmployeeRepository;
import com.example.royale_air_maroc.services.CompanyService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private CompanyRepository companyRepository;
    private EmployeeRepository employeeRepository;

    @Override
    public RequestCompany getCompany(String companyName) {
        if (companyName == null) {
            return null;
        }
        return CompanyMapper.toResponse(companyRepository.findByNameIgnoreCase(companyName));
    }

    @Override
    public List<RequestCompany> getAllCompany() {
        return companyRepository.findAll().stream().map(CompanyMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public RequestCompany createNewCompany(RequestCompany companyInfo) {
        if (companyInfo == null) {
            return null;
        }
        Company company = companyRepository.findByNameIgnoreCase(companyInfo.name());
        if (company == null) {
            List<Employee> employees = new ArrayList<>();
            for (String employeeMat : companyInfo.employees()) {
                Employee emp = employeeRepository.findByEmployeeNumber(employeeMat);
                employees.add(emp);
            }

            company = new Company();
            company.setName(companyInfo.name());
            company.setEmployees(employees);
            company.setIsDeleted(false);
            return CompanyMapper.toResponse(company);
        }
        return null;
    }

    @Override
    public RequestCompany updateCompanyInfo(String nameCompany, RequestCompany companyInfo) {
        if (companyInfo == null) {
            return null;
        }
        Company company = companyRepository.findByNameIgnoreCase(nameCompany);
        if (company == null) {
            return null;
        }
        company.setName(companyInfo.name());
        companyRepository.save(company);
        return CompanyMapper.toResponse(company);
    }

    @Override
    public boolean deleteCompany(String companyName) {
        if (companyName == null) {
            return false;
        }
        Company company = companyRepository.findByNameIgnoreCase(companyName);
        if (company == null) {
            return false;
        }
        companyRepository.delete(company);
        return true;
    }
}
