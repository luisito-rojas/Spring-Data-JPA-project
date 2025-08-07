package com.lr.springdatajpa.entities.entity2;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

//@Getter
//@Setter
@Entity
//@AllArgsConstructor
//@NoArgsConstructor
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;


    //la nueva columna autor_id se va a crear en la tabla Libro
    @OneToMany(cascade=CascadeType.ALL)
    @JoinColumn(name = "autor_id")
    //VAMOS A GENERAR UNA LISTA DE LIBROS
    private List<Libro> lista_libros = new ArrayList<>();

    public Autor() {
    }

    public Autor(Long id, String nombre, List<Libro> lista_libros) {
        this.id = id;
        this.nombre = nombre;
        this.lista_libros = lista_libros;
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

    public List<Libro> getLista_libros() {
        return lista_libros;
    }

    public void setLista_libros(List<Libro> lista_libros) {
        this.lista_libros = lista_libros;
    }
}
