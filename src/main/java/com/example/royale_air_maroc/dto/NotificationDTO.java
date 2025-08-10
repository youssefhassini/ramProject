package com.example.royale_air_maroc.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationDTO {
    private Long id;
    private String message;
    private String type;
    private LocalDateTime date;
    private Boolean status;
    private Long employeeId;  // Représentation simplifiée de l'employé
    private Boolean isDeleted;


}