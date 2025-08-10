package com.example.royale_air_maroc.service;



import com.example.royale_air_maroc.domain.entity.Badge;
import com.example.royale_air_maroc.domain.entity.Company;
import com.example.royale_air_maroc.domain.entity.Employee;
import com.example.royale_air_maroc.dto.badgeDTO;
import com.example.royale_air_maroc.mapper.BadgeMapper;
import com.example.royale_air_maroc.repository.BadgeRepository;
import com.example.royale_air_maroc.repository.CompanyRepository;
import com.example.royale_air_maroc.repository.EmployeeRepository;
import com.example.royale_air_maroc.services.BadgeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implémentation du service de gestion des badges - 4 opérations principales
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class BadgeServiceImpl implements BadgeService {

    private final BadgeRepository badgeRepository;
    private final EmployeeRepository employeeRepository;
    private final CompanyRepository companyRepository;
    private final BadgeMapper badgeMapper;

    /**
     * Créer un nouveau badge
     */
    @Override
    public badgeDTO createBadge(badgeDTO badgeDTO) {
        log.info("Création d'un nouveau badge pour l'employé {} et la compagnie {}",
                badgeDTO.getEmployeeId(), badgeDTO.getCompanyId());

        // Validation des données obligatoires
        validateBadgeDTO(badgeDTO);

        // Vérifier si l'employé existe
        Employee employee = findEmployeeById(badgeDTO.getEmployeeId());

        // Vérifier si la compagnie existe
        Company company = findCompanyById(badgeDTO.getCompanyId());

        // Vérifier s'il existe déjà un badge actif pour cet employé et cette compagnie
        checkExistingActiveBadge(badgeDTO.getEmployeeId(), badgeDTO.getCompanyId());

        // Créer l'entité Badge avec les relations complètes
        Badge badge = badgeMapper.toEntityWithRelations(badgeDTO, employee, company);

        // Définir les valeurs par défaut
        setDefaultValues(badge);

        // Sauvegarder
        Badge savedBadge = badgeRepository.save(badge);

        log.info("Badge créé avec succès avec l'ID: {}", savedBadge.getId());
        return badgeMapper.toDTO(savedBadge);
    }

    /**
     * Chercher tous les badges actifs
     */
    @Override
    @Transactional(readOnly = true)
    public List<badgeDTO> getAllBadges() {
        log.info("Récupération de tous les badges actifs");

        List<Badge> badges = badgeRepository.findAllActiveWithDetails();
        log.info("Nombre de badges actifs trouvés: {}", badges.size());

        return badgeMapper.toDTOList(badges);
    }

    /**
     * Chercher tous les badges actifs avec pagination
     */
    @Override
    @Transactional(readOnly = true)
    public Page<badgeDTO> getAllBadges(Pageable pageable) {
        log.info("Récupération des badges actifs avec pagination - Page: {}, Taille: {}",
                pageable.getPageNumber(), pageable.getPageSize());

        // Récupérer tous les badges actifs
        List<badgeDTO> allActiveBadges = getAllBadges();

        // Appliquer la pagination manuellement
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), allActiveBadges.size());

        if (start > allActiveBadges.size()) {
            return new PageImpl<>(List.of(), pageable, allActiveBadges.size());
        }

        List<badgeDTO> pageContent = allActiveBadges.subList(start, end);
        log.info("Page récupérée avec {} éléments sur un total de {}", pageContent.size(), allActiveBadges.size());

        return new PageImpl<>(pageContent, pageable, allActiveBadges.size());
    }

    /**
     * Chercher un badge par son ID
     */
    @Override
    @Transactional(readOnly = true)
    public Optional<badgeDTO> getBadgeById(Long id) {
        log.info("Recherche du badge avec l'ID: {}", id);

        if (id == null) {
            log.warn("ID du badge est null");
            return Optional.empty();
        }

        Optional<Badge> badgeOpt = badgeRepository.findActiveByIdWithDetails(id);
        if (badgeOpt.isPresent()) {
            log.info("Badge trouvé avec l'ID: {}", id);
            return Optional.of(badgeMapper.toDTO(badgeOpt.get()));
        } else {
            log.info("Aucun badge actif trouvé avec l'ID: {}", id);
            return Optional.empty();
        }
    }

    /**
     * Chercher des badges par employé
     */
    @Override
    @Transactional(readOnly = true)
    public List<badgeDTO> getBadgesByEmployeeId(Long employeeId) {
        log.info("Recherche des badges pour l'employé: {}", employeeId);

        if (employeeId == null) {
            log.warn("ID de l'employé est null");
            return List.of();
        }

        List<Badge> badges = badgeRepository.findActiveByEmployeeId(employeeId);
        log.info("Nombre de badges trouvés pour l'employé {}: {}", employeeId, badges.size());

        return badgeMapper.toDTOList(badges);
    }

    /**
     * Chercher des badges par compagnie
     */
    @Override
    @Transactional(readOnly = true)
    public List<badgeDTO> getBadgesByCompanyId(Long companyId) {
        log.info("Recherche des badges pour la compagnie: {}", companyId);

        if (companyId == null) {
            log.warn("ID de la compagnie est null");
            return List.of();
        }

        List<Badge> badges = badgeRepository.findActiveByCompanyId(companyId);
        log.info("Nombre de badges trouvés pour la compagnie {}: {}", companyId, badges.size());

        return badgeMapper.toDTOList(badges);
    }

    /**
     * Modifier un badge existant
     */
    @Override
    public badgeDTO updateBadge(Long id, badgeDTO badgeDTO) {
        log.info("Modification du badge avec l'ID: {}", id);

        // Récupérer le badge existant
        Badge existingBadge = findActiveBadgeById(id);

        // Validation des données
        validateBadgeDTO(badgeDTO);

        // Sauvegarder les anciennes valeurs pour comparaison
        Long oldEmployeeId = existingBadge.getEmployee().getId();
        Long oldCompanyId = existingBadge.getCompany().getId();

        // Vérifier si l'employé a changé
        if (!oldEmployeeId.equals(badgeDTO.getEmployeeId())) {
            Employee employee = findEmployeeById(badgeDTO.getEmployeeId());
            existingBadge.setEmployee(employee);
        }

        // Vérifier si la compagnie a changé
        if (!oldCompanyId.equals(badgeDTO.getCompanyId())) {
            Company company = findCompanyById(badgeDTO.getCompanyId());
            existingBadge.setCompany(company);

            // Vérifier qu'il n'existe pas déjà un autre badge actif pour ce nouvel employé/compagnie
            if (badgeRepository.existsActiveByEmployeeIdAndCompanyId(badgeDTO.getEmployeeId(), badgeDTO.getCompanyId())) {
                throw new IllegalStateException("Un autre badge actif existe déjà pour cet employé dans cette compagnie");
            }
        }

        // Mettre à jour les autres propriétés
        existingBadge.setStartDate(badgeDTO.getStartDate());
        existingBadge.setEndDate(badgeDTO.getEndDate());
        if (badgeDTO.getIsDeleted() != null) {
            existingBadge.setIsDeleted(badgeDTO.getIsDeleted());
        }

        // Validation des dates
        validateDates(existingBadge.getStartDate(), existingBadge.getEndDate());

        // Sauvegarder
        Badge updatedBadge = badgeRepository.save(existingBadge);

        log.info("Badge modifié avec succès avec l'ID: {}", updatedBadge.getId());
        return badgeMapper.toDTO(updatedBadge);
    }

    /**
     * Supprimer un badge de la liste (suppression logique)
     */
    @Override
    public void deleteBadge(Long id) {
        log.info("Suppression logique du badge avec l'ID: {}", id);

        Badge badge = findActiveBadgeById(id);

        // Marquer comme supprimé (suppression logique)
        badge.setIsDeleted(true);
        badgeRepository.save(badge);

        log.info("Badge supprimé logiquement avec succès avec l'ID: {}", id);
    }

    // ================================
    // MÉTHODES PRIVÉES UTILITAIRES
    // ================================

    /**
     * Valide les données d'un DTO Badge
     */
    private void validateBadgeDTO(badgeDTO badgeDTO) {
        if (badgeDTO == null) {
            throw new IllegalArgumentException("Les données du badge ne peuvent pas être null");
        }

        if (badgeDTO.getEmployeeId() == null) {
            throw new IllegalArgumentException("L'ID de l'employé est obligatoire");
        }

        if (badgeDTO.getCompanyId() == null) {
            throw new IllegalArgumentException("L'ID de la compagnie est obligatoire");
        }

        // Validation des dates
        validateDates(badgeDTO.getStartDate(), badgeDTO.getEndDate());
    }

    /**
     * Valide les dates
     */
    private void validateDates(LocalDateTime startDate, LocalDateTime endDate) {
        if (startDate != null && endDate != null) {
            if (startDate.isAfter(endDate)) {
                throw new IllegalArgumentException("La date de début ne peut pas être postérieure à la date de fin");
            }
        }
    }

    /**
     * Trouve un employé par son ID
     */
    private Employee findEmployeeById(Long employeeId) {
        return employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employé introuvable avec l'ID: " + employeeId));
    }

    /**
     * Trouve une compagnie par son ID
     */
    private Company findCompanyById(Long companyId) {
        return companyRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Compagnie introuvable avec l'ID: " + companyId));
    }

    /**
     * Vérifie s'il existe déjà un badge actif pour un employé et une compagnie
     */
    private void checkExistingActiveBadge(Long employeeId, Long companyId) {
        if (badgeRepository.existsActiveByEmployeeIdAndCompanyId(employeeId, companyId)) {
            throw new IllegalStateException("Un badge actif existe déjà pour cet employé dans cette compagnie");
        }
    }

    /**
     * Trouve un badge actif par son ID
     */
    private Badge findActiveBadgeById(Long id) {
        return badgeRepository.findActiveById(id)
                .orElseThrow(() -> new RuntimeException("Badge introuvable avec l'ID: " + id));
    }

    /**
     * Définit les valeurs par défaut pour un nouveau badge
     */
    private void setDefaultValues(Badge badge) {
        // Définir la date de début si elle n'est pas fournie
        if (badge.getStartDate() == null) {
            badge.setStartDate(LocalDateTime.now());
        }

        // S'assurer que le badge n'est pas marqué comme supprimé
        if (badge.getIsDeleted() == null) {
            badge.setIsDeleted(false);
        }
    }
}