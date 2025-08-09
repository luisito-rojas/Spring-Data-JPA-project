package com.lr.springdatajpa.entities.entity4;


import jakarta.persistence.*;

@Entity
public class Propietario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    //Como esta clase Propietario es la clase principal vamos a crear un atributo de la clase Automovil
    /*
    -mappedBy = "propietario" :Se refiere a que se va a relacionar con
    * */
    @OneToOne( mappedBy = "propietario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Automovil automovil;

    public Propietario() {
    }

    public Propietario(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public Propietario(String nombre) {
        this.nombre = nombre;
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

    public Automovil getAutomovil() {
        return automovil;
    }

    public void setAutomovil(Automovil automovil) {
        this.automovil = automovil;
    }
}
