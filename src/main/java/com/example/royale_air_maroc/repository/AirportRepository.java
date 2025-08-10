package com.example.royale_air_maroc.repository;



import com.example.royale_air_maroc.domain.entity.Airport;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AirportRepository extends JpaRepository<Airport, Long> {

    /**
     * Recherche d'aéroports par nom (ignorant la casse) et non supprimés
     */
    @Query("SELECT a FROM Airport a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :keyword, '%')) AND (a.isDeleted = false OR a.isDeleted IS NULL)")
    Page<Airport> findByNameContainingIgnoreCase(@Param("keyword") String keyword, Pageable pageable);

    /**
     * Trouve tous les aéroports actifs (non supprimés)
     */
    @Query("SELECT a FROM Airport a WHERE a.isDeleted = false OR a.isDeleted IS NULL")
    List<Airport> findAllActive();

    /**
     * Trouve un aéroport actif par ID
     */
    @Query("SELECT a FROM Airport a WHERE a.id = :id AND (a.isDeleted = false OR a.isDeleted IS NULL)")
    Optional<Airport> findActiveById(@Param("id") Long id);

    /**
     * Vérifie si un code aéroport existe déjà (ignorant la casse) pour les aéroports actifs
     */
    @Query("SELECT COUNT(a) > 0 FROM Airport a WHERE LOWER(a.airportCode) = LOWER(:code) AND (a.isDeleted = false OR a.isDeleted IS NULL)")
    boolean existsByAirportCodeIgnoreCase(@Param("code") String airportCode);

    List<Airport> findByAirportCodeIgnoreCase(String airportCode);
}