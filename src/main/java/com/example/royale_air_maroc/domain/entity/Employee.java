package com.example.royale_air_maroc.domain.entity;



import com.example.royale_air_maroc.enums.Role;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true)
    private String employeeNumber;
    private String lastName;
    private String firstName;

    @Enumerated(EnumType.STRING)
    private Role role;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    @OneToMany(mappedBy = "employee")
    private List<Badge> badges;

    @OneToMany(mappedBy = "employee")
    private List<Notification> notifications;

    private Boolean isDeleted;
}