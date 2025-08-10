package com.example.royale_air_maroc.mapper;

import com.example.royale_air_maroc.domain.entity.Airport;
import com.example.royale_air_maroc.dto.AirportDTO;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Component

public class AirportMapper {

    // Convertir Entity vers DTO
    public AirportDTO toDTO(Airport airport) {
        if (airport == null) {
            return null;
        }

        AirportDTO dto = new AirportDTO();
        dto.setId(airport.getId());
        dto.setAirportCode(airport.getAirportCode());
        dto.setName(airport.getName());
        dto.setIsDeleted(airport.getIsDeleted());

        // Convertir City vers String (nom de la ville)
        if (airport.getCity() != null) {
            dto.setCityDTO(airport.getCity().getName());
        }

        return dto;
    }

    // Convertir DTO vers Entity
    public Airport toEntity(AirportDTO dto) {
        if (dto == null) {
            return null;
        }

        Airport airport = new Airport();
        airport.setId(dto.getId());
        airport.setAirportCode(dto.getAirportCode());
        airport.setName(dto.getName());
        airport.setIsDeleted(dto.getIsDeleted());

        // Note: Pour la conversion cityDTO (String) vers City (Entity),
        // il faudra récupérer la City depuis la base de données
        // Cette logique sera généralement dans le service

        return airport;
    }

    // Méthode utilitaire pour mettre à jour une entité existante
    public void updateEntityFromDTO(AirportDTO dto, Airport airport) {
        if (dto == null || airport == null) {
            return;
        }

        airport.setAirportCode(dto.getAirportCode());
        airport.setName(dto.getName());
        airport.setIsDeleted(dto.getIsDeleted());

        // La mise à jour de la City se fera dans le service
    }
}
