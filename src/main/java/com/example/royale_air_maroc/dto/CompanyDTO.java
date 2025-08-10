package com.example.royale_air_maroc.dto;



import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class CompanyDTO {
        private Long id;
        private String name;
        private Boolean isDeleted;
        private List<Long> employeeIds; // Liste des ID des employés pour éviter une boucle infinie

}
