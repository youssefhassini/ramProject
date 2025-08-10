package com.example.royale_air_maroc.controller;

import com.example.royale_air_maroc.dto.Company.RequestCompany;
import com.example.royale_air_maroc.services.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/companies")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;

    // ✅ Get company by name
    @GetMapping("/{name}")
    public ResponseEntity<RequestCompany> getCompany(@PathVariable("name") String companyName) {
        RequestCompany company = companyService.getCompany(companyName);
        if (company == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(company);
    }

    // ✅ Get all companies
    @GetMapping
    public ResponseEntity<List<RequestCompany>> getAllCompanies() {
        List<RequestCompany> companies = companyService.getAllCompany();
        return ResponseEntity.ok(companies);
    }

    // ✅ Create a new company
    @PostMapping
    public ResponseEntity<RequestCompany> createCompany(@RequestBody RequestCompany companyInfo) {
        RequestCompany createdCompany = companyService.createNewCompany(companyInfo);
        if (createdCompany == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(createdCompany);
    }

    // ✅ Update company info by name
    @PutMapping("/{name}")
    public ResponseEntity<RequestCompany> updateCompany(
            @PathVariable("name") String companyName,
            @RequestBody RequestCompany companyInfo) {
        RequestCompany updatedCompany = companyService.updateCompanyInfo(companyName, companyInfo);
        if (updatedCompany == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedCompany);
    }

    // ✅ Delete company by name
    @DeleteMapping("/{name}")
    public ResponseEntity<Void> deleteCompany(@PathVariable("name") String companyName) {
        boolean deleted = companyService.deleteCompany(companyName);
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
