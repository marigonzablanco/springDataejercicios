package com.hazerta.dataejercicios.modelo.zoo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="zoos")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Zoo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idZoo;

    private Integer tamaño;

    @Column(length = 100, nullable = false)
    private String nombre;

    @Column(length = 100, nullable = false)
    private String pais;

    @Column(length = 100, nullable = false)
    private String ciudad;

    private Double presupuestoAnual;
}
