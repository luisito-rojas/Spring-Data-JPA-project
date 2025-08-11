package com.lr.springdatajpa.pruebas;


import com.lr.springdatajpa.entities.entity4.Automovil;
import com.lr.springdatajpa.entities.entity4.Propietario;
import com.lr.springdatajpa.repositories.repository4.AutomovilRepository;
import com.lr.springdatajpa.repositories.repository4.PropietarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

//@Component
public class Prueba004 implements CommandLineRunner {

    @Autowired
    AutomovilRepository automovilRepository;

    @Autowired
    PropietarioRepository  propietarioRepository;


    @Override
    public void run(String... args) throws Exception {
        //creamos un propietario
        Propietario propietario1 = new Propietario();
        propietario1.setNombre("Luis Rojas");

        Automovil automovil1 = new Automovil();
        automovil1.setMarca("Toyota");
        automovil1.setModelo("Camry");

        propietario1.setAutomovil(automovil1);
        automovil1.setPropietario(propietario1);

        propietarioRepository.save(propietario1);
        automovilRepository.save(automovil1);

        //Leer un propietario
        Long propietarioId = propietario1.getId();
        Propietario propietarioLeido = propietarioRepository.findById(propietarioId).orElse(null);
        if(propietarioLeido != null){
            System.out.println("Propietario Leido: " + propietarioLeido.getNombre());
        }

        //Actualizar el automovil asociado al propietario
        Automovil automovilUpdate = propietario1.getAutomovil();
        automovilUpdate.setMarca("Honda");
        automovilUpdate.setModelo("Civic");
        automovilRepository.save(automovilUpdate);


        //Elimar el propieatrio y su automovil
        propietarioRepository.delete(propietario1);

        //verificar si el propieatrio ah sido eliminado
        Propietario propieatarioDelete = propietarioRepository.findById(propietarioId).orElse(null);
        if(propieatarioDelete == null){
            System.out.println("Propietario eliminado con exito!!!");
        }
    }
}
