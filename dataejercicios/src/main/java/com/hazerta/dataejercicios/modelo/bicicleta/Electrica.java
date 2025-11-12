package com.hazerta.dataejercicios.modelo.bicicleta;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="electricas")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Electrica extends Bicicleta {

    //no se pone el @Id porque lo coge la la clase padre de la que esta extendiendo

    @Column(length = 100, nullable = false)
    private String tipoMotor;

    private Double potencia;

    @OneToOne

    private String numSerie;
}
