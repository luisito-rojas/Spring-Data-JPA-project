package com.lr.springdatajpa.entities.entity3;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Editor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    /*
    -@OneToMany: por que 1 editor va a poder editar N revistas
    -mappedBy: Cuando establecemos una relacion bidireccional entre 2 entidades, generalmente tenemos una entidad propietaria de la relacion (Editor) y una relacion inversa (Revista).
     La entidad propietaria tiene la anotacion que define la relacion (@OneToMany, @OneToOne, etc... ), y la entidad inversa utiliza la anotacion mappedBy para apuntar al atributo de
     la entidad propietaria  que mapea la relacion
    -En este caso mappedBy apunta al atributo editor que tenemos en la clase Revista
    - fetch = FetchType.EAGER:La anotacion fetch se utiliza para especificar como se cargarán los datos de la entidad relacionada cuando se accede a través de la entidad propietaria
            Puedes configurar fetch con 2 valores principales: FetchType.EAGER y FetchType.LAZY
	    EAGER: Indica que los datos de la entidad relacionada se cargaran automáticamente cuando se accede a la entidad propietaria.
	    LAZY: Indica que los datos se cargaran solo cuando se acceda explícitamente a la entidad relacionada

    */
    @OneToMany(mappedBy = "editor", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Revista> revistas = new ArrayList<>();


    public Editor() {
    }

    public Editor(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public List<Revista> getRevistas() {
        return revistas;
    }

    public void setRevistas(List<Revista> revistas) {
        this.revistas = revistas;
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
