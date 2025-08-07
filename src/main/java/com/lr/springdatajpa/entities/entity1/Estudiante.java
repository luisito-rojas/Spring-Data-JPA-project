package com.lr.springdatajpa.entities.entity1;

//Relaciom de tipo unidireccional por que una sola entidad apunta a la otra entidad

import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;

    //en esta clase estudiante definimos con cual tabla se va a relacionar
    @OneToOne(cascade=CascadeType.ALL)
    //vamos a agregar una columna en esta tabla que sera la union de las 2 tablas
    //le indicamos en la tabla Direccion con que columna se va a relacionar
    @JoinColumn(name="direccion_id", referencedColumnName = "id")
    private Direccion direccion;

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

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }
}
