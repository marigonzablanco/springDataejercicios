package com.hazerta.dataejercicios.modelo.bicicleta;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name="bicicletas")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Bicicleta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idBicicleta;

    @Column(length = 100, nullable = false)
    private String numSerie;

    @Column(length = 100, nullable = false)
    private String marca;

    private Double precio;

}
