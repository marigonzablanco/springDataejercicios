package com.hazerta.dataejercicios.modelo.gabinete;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="procuradores")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Procurador {

    @Id
    private String dni;

    @Column(length = 100, nullable = false)
    private String nombre;

    @Column(length = 100, nullable = false)
    private String direccion;

    @ManyToOne
    @JoinColumn(name = "numExpediente", nullable = false, foreignKey = @ForeignKey(name = "FK_Procurador_Asunto"))
    private Asunto asunto;
}
