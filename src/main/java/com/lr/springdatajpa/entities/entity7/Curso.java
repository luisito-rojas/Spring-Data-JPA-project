package com.lr.springdatajpa.entities.entity7;


import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Curso {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    //Esta clase curso es la clase principal xq al eliminar un curso se eliminan los alumnos
    @ManyToMany(mappedBy = "cursos")
    //Creamos un set para que no tengamos alumnos ni cursos repetidos
    private Set<Alumno> alumnos = new HashSet<>();

    public Curso() {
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

    public Set<Alumno> getAlumnos() {
        return alumnos;
    }

    public void setAlumnos(Set<Alumno> alumnos) {
        this.alumnos = alumnos;
    }
}
