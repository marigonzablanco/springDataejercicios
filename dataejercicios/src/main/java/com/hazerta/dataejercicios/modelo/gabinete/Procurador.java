package com.hazerta.dataejercicios.modelo.gabinete;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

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

    @ManyToMany
    @JoinTable(
            name= "procuradores_asuntos",
            joinColumns = @JoinColumn(name = "id_procurador", foreignKey = @ForeignKey(name = "FK_Procuradores_Asuntos_Procurador"), referencedColumnName = "dni"),
            inverseJoinColumns = @JoinColumn(name = "id_asunto", foreignKey = @ForeignKey(name = "FK_Procuradores_Asuntos_Asuntos"), referencedColumnName = "numExpediente")
    )
    private List<Asunto> asuntos;
}
