package com.example.royale_air_maroc.repository;


import com.example.royale_air_maroc.domain.entity.Company;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CompanyRepository extends JpaRepository<Company, Long> {

    @Query("SELECT c FROM Company c WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :keyword, '%')) AND c.isDeleted = false")
    Page<Company> findByNameContainingIgnoreCase(String keyword, Pageable pageable);
    Company findByNameIgnoreCase(String name);
}
