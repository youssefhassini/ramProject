package com.example.royale_air_maroc.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Builder
public class badgeDTO {
        private Long id;
        private Long employeeId;
        private String employeeFirstName; // Optional, useful for display
        private String employeeLastName;  // Optional, useful for display
        private Long companyId;
        private String companyName;       // Optional, useful for display
        private LocalDateTime startDate;
        private LocalDateTime endDate;
        private Boolean isDeleted;
}