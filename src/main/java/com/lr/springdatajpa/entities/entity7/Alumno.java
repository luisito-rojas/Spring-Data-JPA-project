package com.lr.springdatajpa.entities.entity7;


import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Alumno {


    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @ManyToMany(cascade = {CascadeType.MERGE, CascadeType.PERSIST,CascadeType.REMOVE})
    //vamos a crear una tabla intermedia
    @JoinTable(
            name="alumno_curso",
            joinColumns = @JoinColumn(name="alumno_id"),
            inverseJoinColumns = @JoinColumn(name = "curso_id")
    )
    //Creamos un set para que no tengamos alumnos ni cursos repetidos
    private Set<Curso> cursos = new HashSet<>();

    public Alumno() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Set<Curso> getCursos() {
        return cursos;
    }

    public void setCursos(Set<Curso> cursos) {
        this.cursos = cursos;
    }
}
