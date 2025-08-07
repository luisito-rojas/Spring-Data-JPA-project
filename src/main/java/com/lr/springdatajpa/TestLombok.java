package com.lr.springdatajpa;

import com.lr.springdatajpa.entities.entity1.Direccion;

public class TestLombok {
    public static void main(String[] args) {
        Direccion direccion = new Direccion();
        direccion.setCalle("Ejemplo calle");
        System.out.println(direccion.getCalle());
    }
}
