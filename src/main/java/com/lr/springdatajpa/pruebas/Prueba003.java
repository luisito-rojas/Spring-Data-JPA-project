package com.lr.springdatajpa.pruebas;


import com.lr.springdatajpa.entities.entity3.Editor;
import com.lr.springdatajpa.entities.entity3.Revista;
import com.lr.springdatajpa.repositories.repository3.EditorRepository;
import com.lr.springdatajpa.repositories.repository3.RevistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Optional;

//@Component
public class Prueba003 implements CommandLineRunner {

    //Inyectamos las 2 clases
    @Autowired
    EditorRepository editorRepository;

    @Autowired
    RevistaRepository revistaRepository;



    @Override
    public void run(String... args) throws Exception {
        /*Como nuestra app es bidireccional
            1ro- Creamos un Editor
            2do- Creamos 2 revistas
            3ro- Agregamos a la lista las revistas que creamos
        */

        //Crear un nuevo editor
        Editor editor1 = new Editor();
        editor1.setNombre("Editorial Porrua");


        Editor editor2 = new Editor();
        editor2.setNombre("Editorial Zepeda");


        // Crear revistas y agregarlas al editor
        Revista revista1 = new Revista();
        revista1.setNombre("Policiaca");
        revista1.setEditor(editor1);

        Revista revista2 = new Revista();
        revista2.setNombre("Espectaculos");
        revista2.setEditor(editor1);

        Revista revista3 = new Revista();
        revista3.setNombre("Noticias Internacionales");
        revista3.setEditor(editor2);

        //agregamos las revistas a la lista
        editor1.getRevistas().add(revista1);
        editor1.getRevistas().add(revista2);

        editor2.getRevistas().add(revista3);
        editor2.getRevistas().add(revista2);




        editorRepository.save(editor1);

        //ya no seria necesario guardar las revistas se guardan automaticamente por que la cascada es de tipo ALL
        //SI GUARDAMOS EL EDITOR TAMBIEN SE GUARDAN LAS REVISTAS
        revistaRepository.save(revista1);
        revistaRepository.save(revista2);


        //leer el editor recien guardado y sus revistas
        Optional<Editor> editorGuardado = editorRepository.findById(editor1.getId());
        if(editorGuardado.isPresent()){
            Editor editorObtenido = editorGuardado.get();
            System.out.println("Editor Obtenido : " + editorObtenido.getNombre());

            //Actualizar el nombre del editor
            editorObtenido.setNombre("Nuevo Editorial Porrua");
            editorRepository.save(editorObtenido);
            System.out.println("Editor Actualizado: " + editorObtenido.getNombre());

            //creamos otra revista
            Revista revista4 = new Revista();
            revista4.setNombre("Deportes");
            revista4.setEditor(editorObtenido);
            revistaRepository.save(revista4);
            System.out.println("Revista Creada: " + revista4.getNombre());

            //eliminamos la revista
            Optional<Revista> revistaOptional = revistaRepository.findById(revista1.getId());
            if(revistaOptional.isPresent()){
                Revista revistaEliminar = revistaOptional.get();
                revistaRepository.delete(revistaEliminar);
                System.out.println("Revista Eliminada: " + revistaEliminar.getNombre());
            }else{
                System.out.println("Revista no encontrada");
            }

        }else{
            System.out.println("Editor no encontrado");
        }


    }

}