package com.example.royale_air_maroc.dto.Employee;

import lombok.Builder;

@Builder
public record EmployeeResponse(
        String name,
        String lastName,
        String mat,
        String CompanyName
) {
}
