package com.lr.springdatajpa.entities.entity3;

import jakarta.persistence.*;


@Entity
public class Revista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;


    //Esta clase va a tener Muchas revistas y como es bidireccional por eso le colocamos el @ManyToOne
    @ManyToOne
    //Cuando esta clase se mapie en la BD se va a crear una nueva columna que se llamara editor_id
    @JoinColumn(name="editor_id")
    //Creamos un atributo de tipo Editor
    private Editor editor;

    public Editor getEditor() {
        return editor;
    }

    public void setEditor(Editor editor) {
        this.editor = editor;
    }

    public Revista() {
    }

    public Revista(Long id, String nombre) {
        this.id = id;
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
}
