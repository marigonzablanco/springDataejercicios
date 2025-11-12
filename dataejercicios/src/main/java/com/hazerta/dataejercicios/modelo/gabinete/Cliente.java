package com.hazerta.dataejercicios.modelo.gabinete;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="clientes")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Cliente {

    @Id
    private String dni;

    @Column(length = 100, nullable = false)
    private String nombre;

    @Column(length = 100, nullable = false)
    private String direccion;

}
