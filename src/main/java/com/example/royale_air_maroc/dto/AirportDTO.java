package com.example.royale_air_maroc.dto;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;
public class AirportDTO {

        private Long id;
        private String airportCode;
        private String name;
        private Boolean isDeleted;
        private String cityDTO;

        //  Constructeur par défaut
        public AirportDTO() {
        }

        //  Constructeur avec tous les champs
        public AirportDTO(Long id, String airportCode, String name, Boolean isDeleted, String cityDTO) {
                this.id = id;
                this.airportCode = airportCode;
                this.name = name;
                this.isDeleted = isDeleted;
                this.cityDTO = cityDTO;
        }

        //  Getters
        public Long getId() {
                return id;
        }

        public String getAirportCode() {
                return airportCode;
        }

        public String getName() {
                return name;
        }

        public Boolean getIsDeleted() {
                return isDeleted;
        }

        public String getCityDTO() {
                return cityDTO;
        }

        //  Setters
        public void setId(Long id) {
                this.id = id;
        }

        public void setAirportCode(String airportCode) {
                this.airportCode = airportCode;
        }

        public void setName(String name) {
                this.name = name;
        }

        public void setIsDeleted(Boolean isDeleted) {
                this.isDeleted = isDeleted;
        }

        public void setCityDTO(String  cityDTO) {
                this.cityDTO = cityDTO;
        }
}