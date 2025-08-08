package com.lr.springdatajpa.pruebas;

import com.lr.springdatajpa.entities.entity2.Autor;
import com.lr.springdatajpa.entities.entity2.Libro;
import com.lr.springdatajpa.repositories.repository2.AutorRepository;
import com.lr.springdatajpa.repositories.repository2.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

//@Component
public class Prueba002 implements CommandLineRunner {
    @Autowired
    AutorRepository autorRepository;

    @Autowired
    LibroRepository libroRepository;

    @Override
    public void run(String... args) throws Exception {


        //Creamos el autor
        Autor autor = new Autor();
        autor.setNombre("autor_1");

        //Creamos un libro y le agregamos el autor
        Libro libro1 = new Libro();
        libro1.setTitulo("Titulo 01");

        Libro libro2 = new Libro();
        libro2.setTitulo("Titulo 02");

        Libro libro3 = new Libro();
        libro3.setTitulo("Titulo 03");

        autor.getLista_libros().add(libro1);
        autor.getLista_libros().add(libro2);

        autorRepository.save(autor);

        Optional<Autor> autorGuardado = autorRepository.findById(autor.getId());
        autorGuardado.ifPresent(a ->{
            System.out.println("Autor leido por Id: " + a.getNombre());

            a.setNombre("Nuevo nombre del autor");
            autorRepository.save(a);
            System.out.println("Autor actualizado: " + a.getNombre());
        });

        List<Autor> autores = autorRepository.findAll();
        System.out.println("Lista de Autores: ");
        for(Autor a : autores){
            System.out.println("- " + a.getNombre());
        }
        autorRepository.delete(autor);
        System.out.println("Autor Eliminado");




    }



}
