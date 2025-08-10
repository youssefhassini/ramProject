package com.example.royale_air_maroc.dto.Employee;

import jakarta.annotation.Nullable;
import lombok.Builder;
import org.antlr.v4.runtime.misc.NotNull;

@Builder
public record EmployeeRequest(
        String name,
        String lastname,
        String mat,
        String companyName
) {
}
