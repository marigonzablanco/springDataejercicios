package com.hazerta.dataejercicios.modelo.zoo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="animales")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idAnimal;

    @Column(length = 100, nullable = false)
    private String paisOrigen;

    @Column(length = 100, nullable = false)
    private String sexo;

    @Column(length = 100, nullable = false)
    private String Continente;

    @Column(length = 100, nullable = false)
    private String documento;

    @ManyToOne
    @JoinColumn(name = "id_Especie", nullable = false, foreignKey = @ForeignKey(name = "FK_Animal_Especie"))
    private Especie especie;

    @ManyToOne
    @JoinColumn(name = "id_Zoo", nullable = false, foreignKey = @ForeignKey(name = "FK_Animal_Zoo"))
    private Zoo zoo;

}
