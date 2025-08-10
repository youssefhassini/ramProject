package com.example.royale_air_maroc.repository;

import com.example.royale_air_maroc.domain.entity.City;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CityRepository extends JpaRepository<City, Long> {

    /**
     * Trouve toutes les villes actives (non supprimées)
     */
    @Query("SELECT c FROM City c LEFT JOIN FETCH c.country WHERE c.isDeleted = false OR c.isDeleted IS NULL")
    List<City> findAllActive();

    /**
     * Trouve toutes les villes actives avec pagination
     */
    @Query("SELECT c FROM City c LEFT JOIN FETCH c.country WHERE c.isDeleted = false OR c.isDeleted IS NULL")
    Page<City> findAllActive(Pageable pageable);

    /**
     * Trouve une ville par ID si elle est active
     */
    @Query("SELECT c FROM City c LEFT JOIN FETCH c.country WHERE c.id = :id AND (c.isDeleted = false OR c.isDeleted IS NULL)")
    Optional<City> findByIdWithCountry(@Param("id") Long id);

    /**
     * Recherche par nom avec pagination (villes actives uniquement)
     */
    @Query("SELECT c FROM City c LEFT JOIN FETCH c.country WHERE (c.isDeleted = false OR c.isDeleted IS NULL) " +
            "AND LOWER(c.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<City> findByNameContainingIgnoreCaseAndActive(@Param("keyword") String keyword, Pageable pageable);

    /**
     * Trouve les villes actives par pays
     */
    @Query("SELECT c FROM City c LEFT JOIN FETCH c.country WHERE c.country.id = :countryId AND (c.isDeleted = false OR c.isDeleted IS NULL)")
    List<City> findByCountryIdAndActive(@Param("countryId") Long countryId);

    /**
     * Trouve la première ville par nom (insensible à la casse) parmi les villes actives
     */
    @Query("SELECT c FROM City c LEFT JOIN FETCH c.country WHERE LOWER(c.name) = LOWER(:name) AND (c.isDeleted = false OR c.isDeleted IS NULL)")
    Optional<City> findFirstByNameIgnoreCaseAndActive(@Param("name") String name);

    /**
     * Vérifie si une ville existe par nom (insensible à la casse) parmi les villes actives
     */
    @Query("SELECT COUNT(c) > 0 FROM City c WHERE LOWER(c.name) = LOWER(:name) AND (c.isDeleted = false OR c.isDeleted IS NULL)")
    boolean existsByNameIgnoreCaseAndActive(@Param("name") String name);

    /**
     * Trouve une ville par code parmi les villes actives
     */
    @Query("SELECT c FROM City c LEFT JOIN FETCH c.country WHERE c.code = :code AND (c.isDeleted = false OR c.isDeleted IS NULL)")
    Optional<City> findByCodeAndActive(@Param("code") String code);

    /**
     * Vérifie si une ville existe par code parmi les villes actives
     */
    @Query("SELECT COUNT(c) > 0 FROM City c WHERE c.code = :code AND (c.isDeleted = false OR c.isDeleted IS NULL)")
    boolean existsByCodeAndActive(@Param("code") String code);

    /**
     * Compte le nombre de villes actives
     */
    @Query("SELECT COUNT(c) FROM City c WHERE c.isDeleted = false OR c.isDeleted IS NULL")
    long countActive();

    /**
     * Compte le nombre de villes actives par pays
     */
    @Query("SELECT COUNT(c) FROM City c WHERE c.country.id = :countryId AND (c.isDeleted = false OR c.isDeleted IS NULL)")
    long countByCountryIdAndActive(@Param("countryId") Long countryId);

    /**
     * Trouve les villes actives par pays avec pagination
     */
    @Query("SELECT c FROM City c LEFT JOIN FETCH c.country WHERE c.country.id = :countryId AND (c.isDeleted = false OR c.isDeleted IS NULL)")
    Page<City> findByCountryIdAndActive(@Param("countryId") Long countryId, Pageable pageable);

    /**
     * Recherche avancée par nom et pays
     */
    @Query("SELECT c FROM City c LEFT JOIN FETCH c.country WHERE " +
            "(c.isDeleted = false OR c.isDeleted IS NULL) " +
            "AND LOWER(c.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "AND c.country.id = :countryId")
    Page<City> findByNameContainingIgnoreCaseAndCountryIdAndActive(
            @Param("keyword") String keyword,
            @Param("countryId") Long countryId,
            Pageable pageable);

    List<City> findByNameContaining(String name);

    List<City> findByNameContainingIgnoreCase(String name);
}