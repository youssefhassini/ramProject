package com.example.royale_air_maroc.repository;


import com.example.royale_air_maroc.domain.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("SELECT e FROM Employee e " +
            "WHERE (LOWER(e.firstName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(e.lastName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(e.employeeNumber) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
            "AND e.isDeleted = false")
    Page<Employee> findByKeyword(String keyword, Pageable pageable);

    Employee findByEmployeeNumber(String employeeNumber);

    boolean existsEmployeeByEmployeeNumber(String employeeNumber);

    List<Employee> findByCompany_Name(String companyName);
}