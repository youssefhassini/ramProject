package com.example.royale_air_maroc.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CountryDTO {
    private Long id;
    private String name;
    private Boolean isDeleted;
    private List<Long> cityIds; // On représente les villes par leurs IDs uniquement
}