package com.example.royale_air_maroc.dto.Company;

import lombok.Builder;

import java.util.List;

@Builder
public record RequestCompany(
    String name,
    List<String> employees
) {
}
