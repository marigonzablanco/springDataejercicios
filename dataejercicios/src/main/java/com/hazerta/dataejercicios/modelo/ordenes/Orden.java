package com.hazerta.dataejercicios.modelo.ordenes;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name="ordenes")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Orden {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idOrden;

    private LocalDate fechaEntrega;

    @Column(length = 100, nullable = false)
    private String direccionEngrega;
}
