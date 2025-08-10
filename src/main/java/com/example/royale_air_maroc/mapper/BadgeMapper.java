package com.example.royale_air_maroc.mapper;

import com.example.royale_air_maroc.domain.entity.Badge;
import com.example.royale_air_maroc.domain.entity.Company;
import com.example.royale_air_maroc.domain.entity.Employee;
import com.example.royale_air_maroc.dto.badgeDTO;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BadgeMapper {

    /**
     * Convertit une entité Badge en DTO
     * @param badge l'entité Badge à convertir
     * @return le DTO correspondant
     */
    public badgeDTO toDTO(Badge badge) {
        if (badge == null) {
            return null;
        }

        return badgeDTO.builder()
                .id(badge.getId())
                .employeeId(badge.getEmployee() != null ? badge.getEmployee().getId() : null)
                .employeeFirstName(badge.getEmployee() != null ? badge.getEmployee().getFirstName() : null)
                .employeeLastName(badge.getEmployee() != null ? badge.getEmployee().getLastName() : null)
                .companyId(badge.getCompany() != null ? badge.getCompany().getId() : null)
                .companyName(badge.getCompany() != null ? badge.getCompany().getName() : null)
                .startDate(badge.getStartDate())
                .endDate(badge.getEndDate())
                .isDeleted(badge.getIsDeleted())
                .build();
    }

    /**
     * Convertit un DTO en entité Badge (sans les relations complètes)
     * @param dto le DTO à convertir
     * @return l'entité Badge correspondante
     */
    public Badge toEntity(badgeDTO dto) {
        if (dto == null) {
            return null;
        }

        Badge badge = new Badge();
        badge.setId(dto.getId());
        badge.setStartDate(dto.getStartDate());
        badge.setEndDate(dto.getEndDate());
        badge.setIsDeleted(dto.getIsDeleted());

        // Création des objets Employee et Company avec seulement les IDs
        // Les relations complètes devront être gérées dans le service
        if (dto.getEmployeeId() != null) {
            Employee employee = new Employee();
            employee.setId(dto.getEmployeeId());
            badge.setEmployee(employee);
        }

        if (dto.getCompanyId() != null) {
            Company company = new Company();
            company.setId(dto.getCompanyId());
            badge.setCompany(company);
        }

        return badge;
    }

    /**
     * Convertit un DTO en entité Badge avec des entités Employee et Company complètes
     * @param dto le DTO à convertir
     * @param employee l'entité Employee complète
     * @param company l'entité Company complète
     * @return l'entité Badge avec les relations complètes
     */
    public Badge toEntityWithRelations(badgeDTO dto, Employee employee, Company company) {
        if (dto == null) {
            return null;
        }

        Badge badge = new Badge();
        badge.setId(dto.getId());
        badge.setEmployee(employee);
        badge.setCompany(company);
        badge.setStartDate(dto.getStartDate());
        badge.setEndDate(dto.getEndDate());
        badge.setIsDeleted(dto.getIsDeleted());

        return badge;
    }

    /**
     * Convertit une liste d'entités Badge en liste de DTOs
     * @param badges la liste d'entités à convertir
     * @return la liste de DTOs correspondante
     */
    public List<badgeDTO> toDTOList(List<Badge> badges) {
        if (badges == null) {
            return null;
        }

        return badges.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Convertit une liste de DTOs en liste d'entités Badge
     * @param dtos la liste de DTOs à convertir
     * @return la liste d'entités correspondante
     */
    public List<Badge> toEntityList(List<badgeDTO> dtos) {
        if (dtos == null) {
            return null;
        }

        return dtos.stream()
                .map(this::toEntity)
                .collect(Collectors.toList());
    }

    /**
     * Met à jour une entité Badge existante avec les données d'un DTO
     * @param badge l'entité existante à mettre à jour
     * @param dto le DTO contenant les nouvelles données
     */
    public void updateEntityFromDTO(Badge badge, badgeDTO dto) {
        if (badge == null || dto == null) {
            return;
        }

        badge.setStartDate(dto.getStartDate());
        badge.setEndDate(dto.getEndDate());
        badge.setIsDeleted(dto.getIsDeleted());

        // Note: Les relations Employee et Company ne sont pas mises à jour ici
        // car cela nécessiterait de récupérer les entités depuis la base de données
        // Cette logique doit être gérée dans le service
    }

    /**
     * Crée un DTO Badge vide avec des valeurs par défaut
     * @return un DTO Badge avec des valeurs par défaut
     */
    public badgeDTO createEmptyDTO() {
        return badgeDTO.builder()
                .isDeleted(false)
                .build();
    }

    /**
     * Crée une entité Badge vide avec des valeurs par défaut
     * @return une entité Badge avec des valeurs par défaut
     */
    public Badge createEmptyEntity() {
        Badge badge = new Badge();
        badge.setIsDeleted(false);
        return badge;
    }

    /**
     * Copie les propriétés d'un DTO vers une entité existante (sans les relations)
     * @param source le DTO source
     * @param target l'entité cible
     */
    public void copyDtoToEntity(badgeDTO source, Badge target) {
        if (source == null || target == null) {
            return;
        }

        if (source.getId() != null) {
            target.setId(source.getId());
        }
        target.setStartDate(source.getStartDate());
        target.setEndDate(source.getEndDate());
        target.setIsDeleted(source.getIsDeleted());
    }

    /**
     * Copie les propriétés d'une entité vers un DTO existant
     * @param source l'entité source
     * @param target le DTO cible
     */
    public void copyEntityToDto(Badge source, badgeDTO target) {
        if (source == null || target == null) {
            return;
        }

        target.setId(source.getId());
        target.setEmployeeId(source.getEmployee() != null ? source.getEmployee().getId() : null);
        target.setEmployeeFirstName(source.getEmployee() != null ? source.getEmployee().getFirstName() : null);
        target.setEmployeeLastName(source.getEmployee() != null ? source.getEmployee().getLastName() : null);
        target.setCompanyId(source.getCompany() != null ? source.getCompany().getId() : null);
        target.setCompanyName(source.getCompany() != null ? source.getCompany().getName() : null);
        target.setStartDate(source.getStartDate());
        target.setEndDate(source.getEndDate());
        target.setIsDeleted(source.getIsDeleted());
    }

    /**
     * Vérifie si un DTO Badge est valide
     * @param dto le DTO à valider
     * @return true si le DTO est valide, false sinon
     */
    public boolean isValidDTO(badgeDTO dto) {
        if (dto == null) {
            return false;
        }

        // Vérifications de base
        if (dto.getEmployeeId() == null || dto.getCompanyId() == null) {
            return false;
        }

        // Vérification des dates
        if (dto.getStartDate() != null && dto.getEndDate() != null) {
            return !dto.getStartDate().isAfter(dto.getEndDate());
        }

        return true;
    }

    /**
     * Vérifie si une entité Badge est valide
     * @param badge l'entité à valider
     * @return true si l'entité est valide, false sinon
     */
    public boolean isValidEntity(Badge badge) {
        if (badge == null) {
            return false;
        }

        // Vérifications de base
        if (badge.getEmployee() == null || badge.getCompany() == null) {
            return false;
        }

        // Vérification des dates
        if (badge.getStartDate() != null && badge.getEndDate() != null) {
            return !badge.getStartDate().isAfter(badge.getEndDate());
        }

        return true;
    }

    /**
     * Crée un DTO Badge à partir d'IDs seulement
     * @param employeeId l'ID de l'employé
     * @param companyId l'ID de l'entreprise
     * @return un DTO Badge basique
     */
    public badgeDTO createDTOFromIds(Long employeeId, Long companyId) {
        return badgeDTO.builder()
                .employeeId(employeeId)
                .companyId(companyId)
                .isDeleted(false)
                .build();
    }
}