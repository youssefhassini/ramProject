package com.example.royale_air_maroc.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

    @Entity
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Getter
    @Setter

    public class Badge {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @ManyToOne
        @JoinColumn(name = "employee_id")
        private Employee employee;

        @ManyToOne
        @JoinColumn(name = "company_id")
        private Company company;

        private LocalDateTime startDate;
        private LocalDateTime endDate;
        private Boolean isDeleted;



}
