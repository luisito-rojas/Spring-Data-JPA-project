package com.lr.springdatajpa.pruebas;


import com.lr.springdatajpa.entities.entity6.Aerolinea;
import com.lr.springdatajpa.entities.entity6.Vuelo;
import com.lr.springdatajpa.repositories.repository6.AerolineaRepository;
import com.lr.springdatajpa.repositories.repository6.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

//@Component
//@Transactional
public class Prueba006 implements CommandLineRunner {

    @Autowired
    AerolineaRepository aerolineaRepository;

    @Autowired
    VueloRepository vueloRepository;

    @Override
    public void run(String... args) throws Exception {
        //Crear una Aerolinea con vuelos
        Aerolinea aerolinea1 = new Aerolinea();
        aerolinea1.setNombre("Aeromexico");

        Vuelo vuelo1 = new Vuelo();
        vuelo1.setNumeroVuelo("0001");
        vuelo1.setDestino("Guadalajara");

        Vuelo vuelo2 = new Vuelo();
        vuelo2.setNumeroVuelo("0002");
        vuelo2.setDestino("Monterrey");

        aerolinea1.getVuelos().add(vuelo1);
        aerolinea1.getVuelos().add(vuelo2);

        aerolineaRepository.save(aerolinea1);

        //Leer aerolinea desde el repo
        Aerolinea aerolineaDesdeBd = aerolineaRepository.findById(aerolinea1.getId()).orElse(null);
        System.out.println("Aerolinea: " + aerolineaDesdeBd.getNombre());

        //eliminar aerolinea
        aerolineaRepository.delete(aerolineaDesdeBd);

        //Comprobar que la aerolinea y sus vuelos se hayan eliminado
        List<Vuelo> vuelos = vueloRepository.findAll();
        System.out.println("Numero de vuelos en la BD: " + vuelos.size());



    }
}
