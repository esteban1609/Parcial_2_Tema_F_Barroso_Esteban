/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulp;

import java.time.LocalDate;

/**
 *
 * @author esteb
 */
import java.time.LocalDate;

public class VisitaTecnica {

    private int numeroVisita;
    private String ubicacion;
    private String tamanio;
    private LocalDate fechaCreacion;
    private LocalDate fechaReparacion;
    private String observaciones;
    private Cuadrilla cuadrilla;

    public VisitaTecnica() {
    }

    public VisitaTecnica(int numeroVisita,String ubicacion,String tamanio,LocalDate fechaCreacion,LocalDate fechaReparacion,String observaciones) {

        this.numeroVisita = numeroVisita;
        this.ubicacion = ubicacion;
        this.tamanio = tamanio;
        this.fechaCreacion = fechaCreacion;
        this.fechaReparacion = fechaReparacion;
        this.observaciones = observaciones;
    }

    public void asignarCuadrilla(Cuadrilla c) {
        System.out.println("Cuadrilla asignada");
        this.cuadrilla = c;
    }

    public void finalizarVisita() {
        System.out.println("Visita finalizada");
    }
    
    
}
