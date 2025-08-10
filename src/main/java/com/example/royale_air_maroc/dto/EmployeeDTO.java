package com.example.royale_air_maroc.dto;



import com.example.royale_air_maroc.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class EmployeeDTO {
        private Long id;
        private String employeeNumber;
        private String lastName;
        private String firstName;
        private Boolean isDeleted;
        private List<badgeDTO> badges;
        private List<NotificationDTO> notifications;
        private CompanyDTO company;



    }
