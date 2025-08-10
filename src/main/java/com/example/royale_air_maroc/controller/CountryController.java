package com.example.royale_air_maroc.controller;

import com.example.royale_air_maroc.dto.Country.CountryRequest;
import com.example.royale_air_maroc.dto.Country.CountryResponse;
import com.example.royale_air_maroc.services.CountryService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/countries")
@AllArgsConstructor
public class CountryController {

    private final CountryService countryService;

    // Create a new country
    @PostMapping
    public ResponseEntity<CountryResponse> addCountry(@RequestBody CountryRequest countryRequest) {
        CountryResponse savedCountry = countryService.addNewCountry(countryRequest);
        return ResponseEntity.ok(savedCountry);
    }
    @GetMapping(value = "/allCountries",consumes = "application/json",produces = "application/json")
    public ResponseEntity<List<CountryResponse>> getAllCountries() {
        List<CountryResponse> allCountries = countryService.getAllCountries();
        return ResponseEntity.ok(allCountries);
    }

    @PutMapping(value = "/update/{name}",consumes = "application/json",produces = "application/json")
    public ResponseEntity<CountryResponse> getCountaryByName(@PathVariable String name , @RequestBody CountryRequest countryRequest) {
        CountryResponse country = countryService.updateCountry(name,countryRequest);
        return ResponseEntity.ok(country);
    }
}
