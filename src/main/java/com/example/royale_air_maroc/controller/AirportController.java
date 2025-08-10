package com.example.royale_air_maroc.controller;


import com.example.royale_air_maroc.dto.AirportDTO;
import com.example.royale_air_maroc.services.AirportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Contrôleur REST pour la gestion des aéroports - 4 opérations principales
 */
@RestController
@RequestMapping("/api/airports")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Slf4j
public class AirportController {

    private final AirportService airportService;

    /**
     * Endpoint de vérification de santé
     */
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Airport service is running");
    }

    /**
     * 1. Créer un nouvel aéroport
     * POST /api/airports
     */
    @PostMapping
    public ResponseEntity<?> createAirport(@RequestBody AirportDTO airportDTO) {
        log.info("=== CRÉATION D'UN AÉROPORT ===");
        log.info("Données reçues: {}", airportDTO);

        try {
            AirportDTO createdAirport = airportService.createAirport(airportDTO);
            log.info("Aéroport créé avec succès: {}", createdAirport);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdAirport);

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
     * 2. Chercher tous les aéroports actifs
     * GET /api/airports
     */
    @GetMapping
    public ResponseEntity<?> getAllAirports() {
        log.info("=== RÉCUPÉRATION DE TOUS LES AÉROPORTS ===");

        try {
            List<AirportDTO> airports = airportService.getAllAirports();
            log.info("Nombre d'aéroports trouvés: {}", airports.size());
            return ResponseEntity.ok(airports);

        } catch (Exception e) {
            log.error("Erreur lors de la récupération des aéroports: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la récupération des aéroports: " + e.getMessage());
        }
    }

    /**
     * 2bis. Chercher tous les aéroports actifs avec pagination
     * GET /api/airports/page
     */
    @GetMapping("/page")
    public ResponseEntity<?> getAllAirportsWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("=== RÉCUPÉRATION DES AÉROPORTS AVEC PAGINATION ===");

        try {
            Pageable pageable = PageRequest.of(page, size);
            Page<AirportDTO> airports = airportService.getAllAirports(pageable);
            log.info("Page {} récupérée avec {} éléments sur un total de {}",
                    page, airports.getNumberOfElements(), airports.getTotalElements());
            return ResponseEntity.ok(airports);

        } catch (Exception e) {
            log.error("Erreur lors de la récupération paginée des aéroports: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la récupération paginée des aéroports: " + e.getMessage());
        }
    }

    /**
     * 3. Chercher un aéroport par son ID
     * GET /api/airports/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getAirportById(@PathVariable Long id) {
        log.info("=== RECHERCHE DE L'AÉROPORT {} ===", id);

        try {
            Optional<AirportDTO> airport = airportService.getAirportById(id);

            if (airport.isPresent()) {
                log.info("Aéroport trouvé: {}", airport.get());
                return ResponseEntity.ok(airport.get());
            } else {
                log.info("Aucun aéroport trouvé avec l'ID: {}", id);
                return ResponseEntity.notFound().build();
            }

        } catch (Exception e) {
            log.error("Erreur lors de la recherche de l'aéroport {}: {}", id, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la recherche de l'aéroport: " + e.getMessage());
        }
    }

    /**
     * 3bis. Chercher des aéroports par nom
     * GET /api/airports/search
     */
    @GetMapping("/search")
    public ResponseEntity<?> searchAirportsByName(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("=== RECHERCHE D'AÉROPORTS PAR NOM: {} ===", keyword);

        try {
            Pageable pageable = PageRequest.of(page, size);
            Page<AirportDTO> airports = airportService.searchAirportsByName(keyword, pageable);
            log.info("Recherche '{}' - {} résultats trouvés", keyword, airports.getTotalElements());
            return ResponseEntity.ok(airports);

        } catch (Exception e) {
            log.error("Erreur lors de la recherche d'aéroports par nom '{}': {}", keyword, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la recherche: " + e.getMessage());
        }
    }

    /**
     * 4. Modifier un aéroport existant
     * PUT /api/airports/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateAirport(@PathVariable Long id, @RequestBody AirportDTO airportDTO) {
        log.info("=== MODIFICATION DE L'AÉROPORT {} ===", id);
        log.info("Nouvelles données: {}", airportDTO);

        try {
            AirportDTO updatedAirport = airportService.updateAirport(id, airportDTO);
            log.info("Aéroport modifié avec succès: {}", updatedAirport);
            return ResponseEntity.ok(updatedAirport);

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
     * 5. Supprimer un aéroport de la liste (suppression logique)
     * DELETE /api/airports/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAirport(@PathVariable Long id) {
        log.info("=== SUPPRESSION DE L'AÉROPORT {} ===", id);

        try {
            airportService.deleteAirport(id);
            log.info("Aéroport supprimé avec succès (suppression logique)");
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
