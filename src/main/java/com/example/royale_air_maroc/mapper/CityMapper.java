package com.example.royale_air_maroc.mapper;

import com.example.royale_air_maroc.domain.entity.Airport;
import com.example.royale_air_maroc.domain.entity.City;
import com.example.royale_air_maroc.dto.CityDTO;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CityMapper {

    // Convertir Entity vers DTO
    public CityDTO toDTO(City city) {
        if (city == null) {
            return null;
        }

        CityDTO dto = new CityDTO();
        dto.setName(city.getName());
        dto.setIsDeleted(city.getIsDeleted());

        // Convertir Country vers countryId et countryName
        if (city.getCountry() != null) {
            dto.setCountryId(city.getCountry().getId());
            dto.setCountryName(city.getCountry().getName());
        }

        // Convertir List<Airport> vers List<Long> airportIds
        if (city.getAirports() != null && !city.getAirports().isEmpty()) {
            List<Long> airportIds = city.getAirports().stream()
                    .map(Airport::getId)
                    .collect(Collectors.toList());
            dto.setAirportIds(airportIds);
        }

        return dto;
    }

    // Convertir DTO vers Entity
    public City toEntity(CityDTO dto) {
        if (dto == null) {
            return null;
        }

        City city = new City();
        city.setName(dto.getName());
        city.setIsDeleted(dto.getIsDeleted());


        return city;
    }

    // Méthode utilitaire pour mettre à jour une entité existante
    public void updateEntityFromDTO(CityDTO dto, City city) {
        if (dto == null || city == null) {
            return;
        }

        city.setName(dto.getName());
        city.setIsDeleted(dto.getIsDeleted());


    }
}
