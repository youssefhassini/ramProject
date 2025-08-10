package com.example.royale_air_maroc.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;


public class CityDTO {
        private String name;

        public LocalDateTime getCreatedAt() {
                return createdAt;
        }

        public void setCreatedAt(LocalDateTime createdAt) {
                this.createdAt = createdAt;
        }

        public LocalDateTime getUpdatedAt() {
                return updatedAt;
        }

        public void setUpdatedAt(LocalDateTime updatedAt) {
                this.updatedAt = updatedAt;
        }

        public LocalDateTime getDeletedAt() {
                return deletedAt;
        }

        public void setDeletedAt(LocalDateTime deletedAt) {
                this.deletedAt = deletedAt;
        }

        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private LocalDateTime deletedAt;
        public String getCode() {
                return code;
        }

        public void setCode(String code) {
                this.code = code;
        }

        public Boolean getDeleted() {
                return isDeleted;
        }

        public void setDeleted(Boolean deleted) {
                isDeleted = deleted;
        }

        private String code;
        private Long countryId;
        private List<Long> airportIds;
        private Boolean isDeleted;
        private String countryName;

        // ✅ Constructeur par défaut
        public CityDTO() {
        }

        // ✅ Constructeur avec tous les champs
        public CityDTO(String name, Long countryId, List<Long> airportIds, Boolean isDeleted, String countryName) {
                this.name = name;
                this.countryId = countryId;
                this.airportIds = airportIds;
                this.isDeleted = isDeleted;
                this.countryName = countryName;
        }

        // ✅ Getters
        public String getName() {
                return name;
        }

        public Long getCountryId() {
                return countryId;
        }

        public List<Long> getAirportIds() {
                return airportIds;
        }

        public Boolean getIsDeleted() {
                return isDeleted;
        }

        public String getCountryName() {
                return countryName;
        }

        // ✅ Setters

        public void setName(String name) {
                this.name = name;
        }

        public void setCountryId(Long countryId) {
                this.countryId = countryId;
        }

        public void setAirportIds(List<Long> airportIds) {
                this.airportIds = airportIds;
        }

        public void setIsDeleted(Boolean isDeleted) {
                this.isDeleted = isDeleted;
        }

        public void setCountryName(String countryName) {
                this.countryName = countryName;
        }
}