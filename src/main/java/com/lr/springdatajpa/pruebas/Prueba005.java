package com.lr.springdatajpa.pruebas;

import com.lr.springdatajpa.entities.entity5.Equipo;
import com.lr.springdatajpa.entities.entity5.Jugador;
import com.lr.springdatajpa.repositories.repository5.EquipoRepository;
import com.lr.springdatajpa.repositories.repository5.JugadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

//@Component
//@Transactional
public class Prueba005  implements CommandLineRunner  {

    @Autowired
    EquipoRepository equipoRepository;

    @Autowired
    JugadorRepository  jugadorRepository;


    @Override
    public void run(String... args) throws Exception {
        Equipo equipo1 = new Equipo();
        equipo1.setNombre("Chivas");


        Jugador jugador1 = new Jugador();
        jugador1.setNombre("Javier Hernandez");
        jugador1.setNumeroCamiseta(9);

        Jugador jugador2 = new Jugador();
        jugador2.setNombre("Oso Gonzalez");
        jugador2.setNumeroCamiseta(8);


        equipo1.getJugadores().add(jugador1);
        equipo1.getJugadores().add(jugador2);

        //No hace falta agregar el jugador, xq si se elimina un equipo se eleiminan sus jugadores
        equipoRepository.save(equipo1);


        //Leer al equipo y a sus jugadores
        Equipo equipoGuardado = equipoRepository.findById(equipo1.getId()).orElse(null);
        if(equipoGuardado != null){
            System.out.println("Equipo: " + equipoGuardado.getNombre());
            System.out.println("Jugadores en el equipo (Usando LAZY)");
            for(Jugador i : equipo1.getJugadores()){
                System.out.println("-" + i.getNombre() + " Numero de Camisa: " + i.getNumeroCamiseta());
            }
        }

        //Realizar operaciones de actualizacion y eliminacion
        if(equipoGuardado != null){
            //Actualizar un jugador en el equipo
            Jugador jugadorActualizado = equipoGuardado.getJugadores().get(0);
            jugadorActualizado.setNumeroCamiseta(12);
            //No es necesario guardar nuevamente el equipo, ya que las actualizaciones se aplican autmaticamente
            // debido al CascadeType.MERGE

            //Leer el equipo y sus jugadores nuevamente
            Equipo equipoActualizado = equipoRepository.findById(equipo1.getId()).orElse(null);
            if( equipoActualizado != null){
                System.out.println("Equipo actualizado: " + equipoActualizado.getNombre());
                System.out.println("Jugadores Actualizados");
                for(Jugador i: equipoActualizado.getJugadores()){
                    System.out.println("-" + jugador1.getNombre() + " Numero de Camisa # " + jugador1.getNumeroCamiseta() );

                }
                //Eliminar un jugador del equipo
                equipoActualizado.getJugadores().remove(1);

                //No es necesario guardar nuevamente el equipo, ya que las actualizaciones se aplican autmaticamente
                // debido al CascadeType.MERGE
                equipoRepository.delete(equipoActualizado);
            }
        }

        //Verificamos si el equipo ah sido eliminado
        Equipo equipoEliminado = equipoRepository.findById(equipo1.getId()).orElse(null);
        if(equipoEliminado != null){
            System.out.println("Equipo eliminado con exito");
        }



    }
}
