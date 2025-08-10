package com.example.royale_air_maroc.mapper;


import com.example.royale_air_maroc.domain.entity.Notification;
import com.example.royale_air_maroc.dto.NotificationDTO;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {

    // Convertir Entity vers DTO
    public NotificationDTO toDTO(Notification notification) {
        if (notification == null) {
            return null;
        }

        NotificationDTO dto = new NotificationDTO();
        dto.setId(notification.getId());
        dto.setMessage(notification.getMessage());
        dto.setType(notification.getType());
        dto.setDate(notification.getDate());
        dto.setStatus(notification.getStatus());
        dto.setIsDeleted(notification.getIsDeleted());

        // Convertir Employee vers employeeId
        if (notification.getEmployee() != null) {
            dto.setEmployeeId(notification.getEmployee().getId());
        }

        return dto;
    }

    // Convertir DTO vers Entity
    public Notification toEntity(NotificationDTO dto) {
        if (dto == null) {
            return null;
        }

        Notification notification = new Notification();
        notification.setId(dto.getId());
        notification.setMessage(dto.getMessage());
        notification.setType(dto.getType());
        notification.setDate(dto.getDate());
        notification.setStatus(dto.getStatus());
        notification.setIsDeleted(dto.getIsDeleted());

        // Note: Pour la relation Employee, il faudra
        // récupérer cette entité depuis la base de données en utilisant
        // employeeId. Cette logique sera dans le service.

        return notification;
    }

    // Méthode utilitaire pour mettre à jour une entité existante
    public void updateEntityFromDTO(NotificationDTO dto, Notification notification) {
        if (dto == null || notification == null) {
            return;
        }

        notification.setMessage(dto.getMessage());
        notification.setType(dto.getType());
        notification.setDate(dto.getDate());
        notification.setStatus(dto.getStatus());
        notification.setIsDeleted(dto.getIsDeleted());

        // La mise à jour de la relation Employee se fera dans le service
        // en utilisant employeeId du DTO
    }
}