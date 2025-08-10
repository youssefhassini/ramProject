package com.example.royale_air_maroc.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter


public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;


    private String type;

    private LocalDateTime date;

    private Boolean status;


    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;


    private Boolean isDeleted;

}

