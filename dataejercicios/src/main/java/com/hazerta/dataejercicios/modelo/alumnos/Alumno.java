package com.hazerta.dataejercicios.modelo.alumnos;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name="alumno")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Alumno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idAlumno;

    @Column(length = 100, nullable = false)
    private String nombre;

    @Column(length = 100, nullable = false)
    private String direccion;

    @ManyToMany
    @JoinTable(
            name= "alumno_curso",
            joinColumns = @JoinColumn(name = "id_Alumno", foreignKey = @ForeignKey(name = "FK_Alumno_Curso_Alumno"), referencedColumnName = "idAlumno"),
            inverseJoinColumns = @JoinColumn(name = "id_curso", foreignKey = @ForeignKey(name = "FK_Alumno_Curso_Curso"), referencedColumnName = "idCurso")
    )
    private List<Curso> cursos;

}
