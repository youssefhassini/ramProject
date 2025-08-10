package com.example.royale_air_maroc.controller;


import com.example.royale_air_maroc.dto.CityDTO;

import com.example.royale_air_maroc.services.CityService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Contrôleur REST pour la gestion des villes - 4 opérations principales
 */
@RestController
@RequestMapping("/api/cities")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Slf4j
public class CityController {
    @Autowired
    private final CityService cityService;

    /**
     * Endpoint de vérification de santé
     */
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("City service is running");
    }

    /**
     * 1. Créer une nouvelle ville
     * POST /api/cities
     */
    @PostMapping
    public ResponseEntity<?> createCity(@RequestBody CityDTO cityDTO) {
        log.info("=== CRÉATION D'UNE VILLE ===");
        log.info("Données reçues: {}", cityDTO);

        try {
            CityDTO createdCity = cityService.createCity(cityDTO);
            log.info("Ville créée avec succès: {}", createdCity);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCity);

        } catch (IllegalArgumentException e) {
            log.error("Erreur de validation: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Erreur de validation: " + e.getMessage());

        } catch (IllegalStateException e) {
            log.error("Erreur de conflit: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Conflit: " + e.getMessage());

        } catch (RuntimeException e) {
            log.error("Erreur métier: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Erreur: " + e.getMessage());

        } catch (Exception e) {
            log.error("Erreur inattendue: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur interne du serveur: " + e.getMessage());
        }
    }

    /**
     * 2. Chercher toutes les villes actives
     * GET /api/cities
     */
    @GetMapping
    public ResponseEntity<?> getAllCities() {
        log.info("=== RÉCUPÉRATION DE TOUTES LES VILLES ===");

        try {
            List<CityDTO> cities = cityService.getAllCities();
            log.info("Nombre de villes trouvées: {}", cities.size());
            return ResponseEntity.ok(cities);

        } catch (Exception e) {
            log.error("Erreur lors de la récupération des villes: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la récupération des villes: " + e.getMessage());
        }
    }

    /**
     * 2bis. Chercher toutes les villes actives avec pagination
     * GET /api/cities/page
     */
    @GetMapping("/page")
    public ResponseEntity<?> getAllCitiesWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("=== RÉCUPÉRATION DES VILLES AVEC PAGINATION ===");

        try {
            Pageable pageable = PageRequest.of(page, size);
            Page<CityDTO> cities = cityService.getAllCities(pageable);
            log.info("Page {} récupérée avec {} éléments sur un total de {}",
                    page, cities.getNumberOfElements(), cities.getTotalElements());
            return ResponseEntity.ok(cities);

        } catch (Exception e) {
            log.error("Erreur lors de la récupération paginée des villes: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la récupération paginée des villes: " + e.getMessage());
        }
    }

    /**
     * 3. Chercher une ville par son ID
     * GET /api/cities/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getCityById(@PathVariable Long id) {
        log.info("=== RECHERCHE DE LA VILLE {} ===", id);

        try {
            Optional<CityDTO> city = cityService.getCityById(id);

            if (city.isPresent()) {
                log.info("Ville trouvée: {}", city.get());
                return ResponseEntity.ok(city.get());
            } else {
                log.info("Aucune ville trouvée avec l'ID: {}", id);
                return ResponseEntity.notFound().build();
            }

        } catch (Exception e) {
            log.error("Erreur lors de la recherche de la ville {}: {}", id, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la recherche de la ville: " + e.getMessage());
        }
    }

    /**
     * 3bis. Chercher des villes par nom
     * GET /api/cities/search
     */
    @GetMapping("/search")
    public ResponseEntity<?> searchCitiesByName(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("=== RECHERCHE DE VILLES PAR NOM: {} ===", keyword);

        try {
            Pageable pageable = PageRequest.of(page, size);
            Page<CityDTO> cities = cityService.searchCitiesByName(keyword, pageable);
            log.info("Recherche '{}' - {} résultats trouvés", keyword, cities.getTotalElements());
            return ResponseEntity.ok(cities);

        } catch (Exception e) {
            log.error("Erreur lors de la recherche de villes par nom '{}': {}", keyword, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la recherche: " + e.getMessage());
        }
    }

    /**
     * 3ter. Chercher des villes par pays
     * GET /api/cities/country/{countryId}
     */
    @GetMapping("/country/{countryId}")
    public ResponseEntity<?> getCitiesByCountry(@PathVariable Long countryId) {
        log.info("=== RECHERCHE DE VILLES PAR PAYS: {} ===", countryId);

        try {
            List<CityDTO> cities = cityService.getCitiesByCountryId(countryId);
            log.info("Recherche pays '{}' - {} villes trouvées", countryId, cities.size());
            return ResponseEntity.ok(cities);

        } catch (Exception e) {
            log.error("Erreur lors de la recherche de villes par pays '{}': {}", countryId, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la recherche: " + e.getMessage());
        }
    }

    /**
     * 4. Modifier une ville existante
     * PUT /api/cities/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCity(@PathVariable Long id, @RequestBody CityDTO cityDTO) {
        log.info("=== MODIFICATION DE LA VILLE {} ===", id);
        log.info("Nouvelles données: {}", cityDTO);

        try {
            CityDTO updatedCity = cityService.updateCity(id, cityDTO);
            log.info("Ville modifiée avec succès: {}", updatedCity);
            return ResponseEntity.ok(updatedCity);

        } catch (IllegalArgumentException e) {
            log.error("Erreur de validation lors de la modification: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Erreur de validation: " + e.getMessage());

        } catch (IllegalStateException e) {
            log.error("Erreur de conflit lors de la modification: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Conflit: " + e.getMessage());

        } catch (RuntimeException e) {
            log.error("Erreur lors de la modification: {}", e.getMessage());
            return ResponseEntity.notFound().build();

        } catch (Exception e) {
            log.error("Erreur inattendue lors de la modification: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur interne du serveur: " + e.getMessage());
        }
    }

    /**
     * 5. Supprimer une ville de la liste (suppression logique)
     * DELETE /api/cities/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCity(@PathVariable Long id) {
        log.info("=== SUPPRESSION DE LA VILLE {} ===", id);

        try {
            cityService.deleteCity(id);
            log.info("Ville supprimée avec succès (suppression logique)");
            return ResponseEntity.noContent().build();

        } catch (RuntimeException e) {
            log.error("Erreur lors de la suppression: {}", e.getMessage());
            return ResponseEntity.notFound().build();

        } catch (Exception e) {
            log.error("Erreur inattendue lors de la suppression: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur interne du serveur: " + e.getMessage());
        }
    }
}