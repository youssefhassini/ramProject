package com.example.royale_air_maroc.dto.Country;

import lombok.Builder;
import org.springframework.stereotype.Service;

import java.util.List;

@Builder
public record CountryResponse(
        String name,
        List<String> cities
) {
}
