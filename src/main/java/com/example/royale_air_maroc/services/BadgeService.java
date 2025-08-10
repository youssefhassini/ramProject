package com.example.royale_air_maroc.services;

import com.example.royale_air_maroc.dto.badgeDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Interface pour le service de gestion des badges - 4 opérations principales
 */
public interface BadgeService {

    /**
     * Créer un nouveau badge
     * @param badgeDTO les données du badge à créer
     * @return le badge créé
     */
    badgeDTO createBadge(badgeDTO badgeDTO);

    /**
     * Chercher tous les badges actifs
     * @return la liste de tous les badges actifs
     */
    List<badgeDTO> getAllBadges();

    /**
     * Chercher tous les badges actifs avec pagination
     * @param pageable informations de pagination
     * @return page de badges actifs
     */
    Page<badgeDTO> getAllBadges(Pageable pageable);

    /**
     * Chercher un badge par son ID
     * @param id l'ID du badge
     * @return le badge trouvé ou Optional.empty()
     */
    Optional<badgeDTO> getBadgeById(Long id);

    /**
     * Chercher des badges par employé
     * @param employeeId l'ID de l'employé
     * @return la liste des badges de l'employé
     */
    List<badgeDTO> getBadgesByEmployeeId(Long employeeId);

    /**
     * Chercher des badges par compagnie
     * @param companyId l'ID de la compagnie
     * @return la liste des badges de la compagnie
     */
    List<badgeDTO> getBadgesByCompanyId(Long companyId);

    /**
     * Modifier un badge existant
     * @param id l'ID du badge à modifier
     * @param badgeDTO les nouvelles données du badge
     * @return le badge modifié
     */
    badgeDTO updateBadge(Long id, badgeDTO badgeDTO);

    /**
     * Supprimer un badge de la liste (suppression logique)
     * @param id l'ID du badge à supprimer
     */
    void deleteBadge(Long id);
}