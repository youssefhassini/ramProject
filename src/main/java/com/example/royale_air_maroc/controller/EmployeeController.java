package com.example.royale_air_maroc.controller;

import com.example.royale_air_maroc.dto.Employee.EmployeeRequest;
import com.example.royale_air_maroc.dto.Employee.EmployeeResponse;
import com.example.royale_air_maroc.repository.EmployeeRepository;
import com.example.royale_air_maroc.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;
    private final EmployeeRepository employeeRepository;


    @GetMapping(value = "getEmployee/{mat}",consumes = "application/json",produces = "application/json")
    public ResponseEntity<EmployeeResponse> getEmployee(@PathVariable String mat) {
        EmployeeResponse employeeResponse = employeeService.getEmployee(mat);
        return new ResponseEntity<>(employeeResponse, HttpStatus.OK);
    }

    @GetMapping(value="getEmployeeByCompany/{companyName}")
    public ResponseEntity<List<EmployeeResponse>> getEmployeeByCompany(@PathVariable String companyName) {
        List<EmployeeResponse> emps = employeeService.getAllEmployeesByCompanyName(companyName);
        return new ResponseEntity<>(emps, HttpStatus.OK);
    }
    // ✅ Create new employee
    @PostMapping
    public ResponseEntity<EmployeeResponse> addNewEmployee(@RequestBody EmployeeRequest request) {
        EmployeeResponse createdEmployee = employeeService.addNewEmployee(request);
        if (createdEmployee == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(createdEmployee);
    }

    // ✅ Update employee info
    @PutMapping("/{employeeMat}")
    public ResponseEntity<EmployeeResponse> updateEmployee(
            @PathVariable String employeeMat,
            @RequestBody EmployeeRequest request) {
        EmployeeResponse updatedEmployee = employeeService.updateEmployee(employeeMat, request);
        if (updatedEmployee == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedEmployee);
    }

    // ✅ Delete employee by mat
    @DeleteMapping("/{employeeMat}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable String employeeMat) {
        boolean deleted = employeeService.deleteEmployee(employeeMat);
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
