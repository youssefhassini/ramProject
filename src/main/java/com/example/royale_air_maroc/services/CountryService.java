package com.example.royale_air_maroc.services;


import com.example.royale_air_maroc.dto.Country.CountryRequest;
import com.example.royale_air_maroc.dto.Country.CountryResponse;
import org.apache.coyote.Request;

import java.util.List;

public interface CountryService {

    CountryResponse addNewCountry(CountryRequest country);
    List<CountryResponse> getAllCountries();
    CountryResponse updateCountry(String nameCountry , CountryRequest country);

}
