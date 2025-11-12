package com.hazerta.dataejercicios.modelo.ordenes;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="detalle_ordenes")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class DetalleOrden {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idProducto;
    private int cantidad;
    private double precio;

    @ManyToOne
    @JoinColumn(name = "idOrden", nullable = false, foreignKey = @ForeignKey(name = "FK_Detalle_Orden_Orden"))
    private Orden orden;

}
