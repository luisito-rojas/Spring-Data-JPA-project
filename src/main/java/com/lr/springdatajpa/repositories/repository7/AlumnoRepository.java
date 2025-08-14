package com.lr.springdatajpa.repositories.repository7;

import com.lr.springdatajpa.entities.entity7.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
}
