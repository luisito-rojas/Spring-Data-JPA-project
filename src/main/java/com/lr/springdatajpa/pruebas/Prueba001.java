package com.lr.springdatajpa.pruebas;


import com.lr.springdatajpa.entities.entity1.Direccion;
import com.lr.springdatajpa.entities.entity1.Estudiante;
import com.lr.springdatajpa.repositories.repository1.DireccionRepository;
import com.lr.springdatajpa.repositories.repository1.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

//@Component
public class Prueba001 implements CommandLineRunner {

    @Autowired
    DireccionRepository direccionRepository;

    @Autowired
    EstudianteRepository estudianteRepository;



    @Override
    public void run(String... args) throws Exception {

        Direccion direccion = new Direccion();
        direccion.setCalle("Pirules#20");
        direccion.setCiudad("Tlajomulco");
        direccion.setCodigoPostal("45652");

        //Si en la entidad Estudiante usamos el CascadeType.MERGE tenemos que guardar el objeto
        //en el objeto que inyectamos
        //direccionRepository.save(direccion);

        Estudiante estudiante = new Estudiante();
        estudiante.setNombre("Javier Rojas");
        estudiante.setDireccion(direccion);

        estudianteRepository.save(estudiante);

        Iterable<Estudiante>estudiantes = estudianteRepository.findAll();
        for(Estudiante e: estudiantes){
            System.out.println("Estudiante: " + e.getNombre() + " Direccion: " + e.getDireccion().getCalle() + " Codigo Postal: " + e.getDireccion().getCodigoPostal());
        }


    }

}
