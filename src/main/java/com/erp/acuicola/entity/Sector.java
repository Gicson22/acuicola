package com.erp.acuicola.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "sectores")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Sector {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 100)
    private String nombre;
}