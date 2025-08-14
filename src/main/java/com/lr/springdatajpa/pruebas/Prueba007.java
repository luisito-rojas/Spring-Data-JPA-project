package com.lr.springdatajpa.pruebas;

import com.lr.springdatajpa.entities.entity7.Alumno;
import com.lr.springdatajpa.entities.entity7.Curso;
import com.lr.springdatajpa.repositories.repository7.AlumnoRepository;
import com.lr.springdatajpa.repositories.repository7.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional
public class Prueba007 implements CommandLineRunner {

    @Autowired
    private AlumnoRepository alumnoRepository;

    @Autowired
    private CursoRepository cursoRepository;


    @Override
    public void run(String... args) throws Exception {

        //operaciones CRUD
        Alumno alumno1 = new Alumno();
        alumno1.setNombre("Chalis");

        Alumno alumno2 = new Alumno();
        alumno2.setNombre("Martha Mariana");

        Alumno alumno3 = new Alumno();
        alumno3.setNombre("Mariana");

        Alumno alumno4 = new Alumno();
        alumno4.setNombre("Luis");


        Curso curso1 = new Curso();
        curso1.setNombre("Español");

        Curso curso2 = new Curso();
        curso2.setNombre("Matematicas");

        Curso curso3 = new Curso();
        curso3.setNombre("Educacion Fisica");

        alumno1.getCursos().add(curso3);
        alumno1.getCursos().add(curso1);

        alumno2.getCursos().add(curso1);
        alumno2.getCursos().add(curso2);
        alumno2.getCursos().add(curso3);

        alumno3.getCursos().add(curso1);
        alumno3.getCursos().add(curso2);

        alumno4.getCursos().add(curso3);

        alumnoRepository.save(alumno1);
        alumnoRepository.save(alumno2);
        alumnoRepository.save(alumno3);
        alumnoRepository.save(alumno4);

        //Busqueda
        Alumno alumnoRecuperado = alumnoRepository.findById(1L).orElse(null);
        System.out.println("\u001B[32mAlumno recuperado: " + alumnoRecuperado.getNombre());


        Curso cursoRecuperado = cursoRepository.findById(1L).orElse(null);
        System.out.println("\u001B[32mCurso recuperado: " + cursoRecuperado.getNombre());

        System.out.println("\u001B[37m");


        //eliminar un estudiante por su ID utilizando el repositorio
        alumnoRepository.deleteById(4L);



       // cursoRepository.deleteById(1L);

    }
}
