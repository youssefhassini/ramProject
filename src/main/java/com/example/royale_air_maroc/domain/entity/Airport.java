package com.example.royale_air_maroc.domain.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Builder
public class Airport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String airportCode;
    private String name;
    private Boolean isDeleted;

    @ManyToOne
    @JoinColumn(name = "city_id", nullable = false)
    private City city;

}