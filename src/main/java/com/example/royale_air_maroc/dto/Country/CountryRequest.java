package com.example.royale_air_maroc.dto.Country;

import java.util.List;

public record CountryRequest(
        String name,
        List<String> cities

) {
}
