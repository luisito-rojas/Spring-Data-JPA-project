package com.lr.springdatajpa.repositories.repository4;


import com.lr.springdatajpa.entities.entity4.Automovil;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AutomovilRepository extends JpaRepository<Automovil, Long> {
}
