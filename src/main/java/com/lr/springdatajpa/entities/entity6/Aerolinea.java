package com.lr.springdatajpa.entities.entity6;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Aerolinea {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    //Esta clase Aerolinea seria la clase padre
    //"aerolinea" = Es un atributo de tipo Aerolinea que tenemos en la clase Vuelo
    //cascade = CascadeType.REMOVE: Por que si eliminamos una Aerolinea automaticamente se van a eliminar todos sus vuelos
    @OneToMany(mappedBy = "aerolinea", cascade = CascadeType.REMOVE)
    private List<Vuelo> vuelos;

    public List<Vuelo> getVuelos() {
        return vuelos;
    }

    public void setVuelos(List<Vuelo> vuelos) {
        this.vuelos = vuelos;
    }

    public Aerolinea() {
        this.vuelos = new ArrayList<>();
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
}
