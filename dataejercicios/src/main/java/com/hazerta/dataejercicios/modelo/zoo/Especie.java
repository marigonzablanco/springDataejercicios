package com.hazerta.dataejercicios.modelo.zoo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="especies")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Especie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idEspecie;

    @Column(length = 100, nullable = false)
    private String nombreCientifico;

    @Column(length = 100, nullable = false)
    private String nombreVulgar;

    @Column(length = 100, nullable = false)
    private Boolean peligroExtincion;

    private String familia;
}
