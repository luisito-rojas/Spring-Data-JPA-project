package com.lr.springdatajpa.entities.entity5;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Equipo {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String nombre;

    //Un equipo puede tener muchos jugadores
    @OneToMany(mappedBy = "equipo", cascade = CascadeType.MERGE, fetch = FetchType.LAZY)
    private List<Jugador> jugadores = new ArrayList<>();

    public Equipo() {
    }

    public Equipo(Long id, String nombre, List<Jugador> jugadores) {
        this.id = id;
        this.nombre = nombre;
        this.jugadores = jugadores;
    }

    public Equipo(String nombre, List<Jugador> jugadores) {
        this.nombre = nombre;
        this.jugadores = jugadores;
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

    public List<Jugador> getJugadores() {
        return jugadores;
    }

    public void setJugadores(List<Jugador> jugadores) {
        this.jugadores = jugadores;
    }
}
