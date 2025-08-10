package com.example.royale_air_maroc.service;

import com.example.royale_air_maroc.domain.entity.City;
import com.example.royale_air_maroc.domain.entity.Country;
import com.example.royale_air_maroc.dto.Country.CountryRequest;
import com.example.royale_air_maroc.dto.Country.CountryResponse;
import com.example.royale_air_maroc.mapper.CountryMapper;
import com.example.royale_air_maroc.repository.CityRepository;
import com.example.royale_air_maroc.repository.CountryRepository;
import com.example.royale_air_maroc.services.CountryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CountryServiceImpl implements CountryService {

    private final CountryRepository countryRepository;
    private final CityRepository cityRepository;

    @Override
    public CountryResponse addNewCountry(CountryRequest countryRequest) {
        if (countryRequest == null) {
            throw new IllegalArgumentException("Country request cannot be null");
        }

        // Check if country already exists
        countryRepository.findByNameIgnoreCase(countryRequest.name())
                .ifPresent(existing -> {
                    throw new IllegalStateException("Country already exists under name: " + existing.getName());
                });

        // Create and set country
        Country country = new Country();
        country.setName(countryRequest.name());

        // Create and set cities if provided
        List<City> cities = new ArrayList<>();
        if (countryRequest.cities() != null) {
            for (String cityName : countryRequest.cities()) {
                City city = new City();
                city.setName(cityName);
                city.setCountry(country); // link city to country
                cities.add(city);
            }
        }
        country.setCities(cities);

        // Save country (cascade will save cities if configured)
        Country savedCountry = countryRepository.save(country);

        // Convert to response DTO
        return CountryMapper.toCountryResponse(savedCountry);
    }

    @Override
    public List<CountryResponse> getAllCountries() {
        return countryRepository.findAll()
                .stream()
                .map(ct -> {
                    List<String> cities = ct.getCities() != null
                            ? ct.getCities().stream()
                            .map(st -> st.getName())
                            .collect(Collectors.toList())
                            : new ArrayList<>();

                    // Print first city only if exists
                    if (!cities.isEmpty()) {
                        System.out.println(cities.get(0));
                    } else {
                        System.out.println("No cities for country: " + ct.getName());
                    }

                    return CountryResponse.builder()
                            .name(ct.getName())
                            .cities(cities)
                            .build();
                })
                .collect(Collectors.toList());
    }

    @Override
    public CountryResponse updateCountry(String nameCountry, CountryRequest country) {
        try {
            if (country == null) {
                throw new IllegalArgumentException("Country request cannot be null");
            }

            Country countryToBeModified = countryRepository.findByName(nameCountry).orElse(null);
            if (countryToBeModified == null) {
                throw new IllegalStateException("Country does not exist under name: " + nameCountry);
            }
            countryToBeModified.setName(country.name());
            countryToBeModified.setCities(
                    country.cities().stream()
                            .map(ct -> cityRepository.findByNameContainingIgnoreCase(ct).get(0))
                            .collect(Collectors.toList()) // mutable list
            );

            Country savedCountry = countryRepository.save(countryToBeModified);

            return CountryMapper.toCountryResponse(savedCountry);
        }catch (Exception ex){
            ex.printStackTrace();
        }
        return null;
    }
}
