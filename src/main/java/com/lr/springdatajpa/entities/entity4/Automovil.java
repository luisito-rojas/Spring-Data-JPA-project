package com.lr.springdatajpa.entities.entity4;


import jakarta.persistence.*;

@Entity
public class Automovil {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String marca;
    private String modelo;

    //creamos un atributo de tipo Propietario
    @OneToOne(fetch = FetchType.LAZY)
    //creamos una columna extra en esta clase que se llamara propietario_id
    @JoinColumn(name = "propietario_id")
    private Propietario propietario;



    public Automovil() {
    }

    public Automovil(Long id, String marca, String modelo) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
    }

    public Automovil(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }
}
