package com.hazerta.dataejercicios.modelo.gabinete;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name="asuntos")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Asunto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int numExpediente;

    private LocalDateTime fechaInicio;

    private LocalDateTime fechaFin;

    @Column(length = 100, nullable = false)
    private String estado;


    @ManyToOne
    @JoinColumn(name = "dni", foreignKey = @ForeignKey(name = "FK_ASUSNTOS_CLIENTES"))
    private Cliente cliente;

}
