package com.example.royale_air_maroc.controller;


import com.example.royale_air_maroc.dto.badgeDTO;

import com.example.royale_air_maroc.services.BadgeService;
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
 * Contrôleur REST pour la gestion des badges - 4 opérations principales
 */
@RestController
@RequestMapping("/api/badges")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Slf4j
public class BadgeController {

    private final BadgeService badgeService;

    /**
     * Endpoint de vérification de santé
     */
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Badge service is running");
    }

    /**
     * 1. Créer un nouveau badge
     * POST /api/badges
     */
    @PostMapping
    public ResponseEntity<?> createBadge(@RequestBody badgeDTO badgeDTO) {
        log.info("=== CRÉATION D'UN BADGE ===");
        log.info("Données reçues: {}", badgeDTO);

        try {
            badgeDTO createdBadge = badgeService.createBadge(badgeDTO);
            log.info("Badge créé avec succès: {}", createdBadge);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdBadge);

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
     * 2. Chercher tous les badges actifs
     * GET /api/badges
     */
    @GetMapping
    public ResponseEntity<?> getAllBadges() {
        log.info("=== RÉCUPÉRATION DE TOUS LES BADGES ===");

        try {
            List<badgeDTO> badges = badgeService.getAllBadges();
            log.info("Nombre de badges trouvés: {}", badges.size());
            return ResponseEntity.ok(badges);

        } catch (Exception e) {
            log.error("Erreur lors de la récupération des badges: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la récupération des badges: " + e.getMessage());
        }
    }

    /**
     * 2bis. Chercher tous les badges actifs avec pagination
     * GET /api/badges/page
     */
    @GetMapping("/page")
    public ResponseEntity<?> getAllBadgesWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("=== RÉCUPÉRATION DES BADGES AVEC PAGINATION ===");

        try {
            Pageable pageable = PageRequest.of(page, size);
            Page<badgeDTO> badges = badgeService.getAllBadges(pageable);
            log.info("Page {} récupérée avec {} éléments sur un total de {}",
                    page, badges.getNumberOfElements(), badges.getTotalElements());
            return ResponseEntity.ok(badges);

        } catch (Exception e) {
            log.error("Erreur lors de la récupération paginée des badges: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la récupération paginée des badges: " + e.getMessage());
        }
    }

    /**
     * 3. Chercher un badge par son ID
     * GET /api/badges/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getBadgeById(@PathVariable Long id) {
        log.info("=== RECHERCHE DU BADGE {} ===", id);

        try {
            Optional<badgeDTO> badge = badgeService.getBadgeById(id);

            if (badge.isPresent()) {
                log.info("Badge trouvé: {}", badge.get());
                return ResponseEntity.ok(badge.get());
            } else {
                log.info("Aucun badge trouvé avec l'ID: {}", id);
                return ResponseEntity.notFound().build();
            }

        } catch (Exception e) {
            log.error("Erreur lors de la recherche du badge {}: {}", id, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la recherche du badge: " + e.getMessage());
        }
    }

    /**
     * 3bis. Chercher des badges par employé
     * GET /api/badges/employee/{employeeId}
     */
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<?> getBadgesByEmployee(@PathVariable Long employeeId) {
        log.info("=== RECHERCHE DE BADGES PAR EMPLOYÉ: {} ===", employeeId);

        try {
            List<badgeDTO> badges = badgeService.getBadgesByEmployeeId(employeeId);
            log.info("Recherche employé '{}' - {} badges trouvés", employeeId, badges.size());
            return ResponseEntity.ok(badges);

        } catch (Exception e) {
            log.error("Erreur lors de la recherche de badges par employé '{}': {}", employeeId, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la recherche: " + e.getMessage());
        }
    }

    /**
     * 3ter. Chercher des badges par compagnie
     * GET /api/badges/company/{companyId}
     */
    @GetMapping("/company/{companyId}")
    public ResponseEntity<?> getBadgesByCompany(@PathVariable Long companyId) {
        log.info("=== RECHERCHE DE BADGES PAR COMPAGNIE: {} ===", companyId);

        try {
            List<badgeDTO> badges = badgeService.getBadgesByCompanyId(companyId);
            log.info("Recherche compagnie '{}' - {} badges trouvés", companyId, badges.size());
            return ResponseEntity.ok(badges);

        } catch (Exception e) {
            log.error("Erreur lors de la recherche de badges par compagnie '{}': {}", companyId, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la recherche: " + e.getMessage());
        }
    }

    /**
     * 4. Modifier un badge existant
     * PUT /api/badges/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBadge(@PathVariable Long id, @RequestBody badgeDTO badgeDTO) {
        log.info("=== MODIFICATION DU BADGE {} ===", id);
        log.info("Nouvelles données: {}", badgeDTO);

        try {
            badgeDTO updatedBadge = badgeService.updateBadge(id, badgeDTO);
            log.info("Badge modifié avec succès: {}", updatedBadge);
            return ResponseEntity.ok(updatedBadge);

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
     * 5. Supprimer un badge de la liste (suppression logique)
     * DELETE /api/badges/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBadge(@PathVariable Long id) {
        log.info("=== SUPPRESSION DU BADGE {} ===", id);

        try {
            badgeService.deleteBadge(id);
            log.info("Badge supprimé avec succès (suppression logique)");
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
