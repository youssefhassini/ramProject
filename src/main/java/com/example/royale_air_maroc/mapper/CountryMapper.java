package com.example.royale_air_maroc.mapper;


import com.example.royale_air_maroc.domain.entity.Country;
import com.example.royale_air_maroc.domain.entity.City;
import com.example.royale_air_maroc.dto.Country.CountryResponse;
import com.example.royale_air_maroc.dto.CountryDTO;
import com.example.royale_air_maroc.repository.CityRepository;
import lombok.Builder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@Builder
public class CountryMapper {
    public static CountryResponse toCountryResponse(Country country) {
        return CountryResponse.builder()
                .name(country.getName())
                .cities(country.getCities()
                        .stream()
                        .map(City::getName)
                        .collect(Collectors.toList()))
                .build();
    }

    public static Country toCountry(CountryResponse countryResponse) {
        Country country = new Country();
        country.setName(countryResponse.name());

        // Convert city names to City entities
        if (countryResponse.cities() != null) {
            List<City> cityEntities = countryResponse.cities()
                    .stream()
                    .map(cityName -> {
                        City city = new City();
                        city.setName(cityName);
                        city.setCountry(country); // Link back to country
                        return city;
                    })
                    .collect(Collectors.toList());

            country.setCities(cityEntities);
        }

        return country;
    }
}
