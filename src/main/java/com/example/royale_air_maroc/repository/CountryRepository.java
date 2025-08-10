package com.example.royale_air_maroc.repository;


import com.example.royale_air_maroc.domain.entity.City;
import com.example.royale_air_maroc.domain.entity.Country;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CountryRepository extends JpaRepository<Country, Long> {

    @Query("SELECT c FROM Country c WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :keyword, '%')) AND c.isDeleted = false")
    List<Country> findByNameContainingIgnoreCase(String keyword, Pageable pageable);

    Optional<Country> findByName(String name);

    Optional<Country> findByNameIgnoreCase(String name);
}