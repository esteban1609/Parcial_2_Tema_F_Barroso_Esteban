/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulp;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author esteb
 */
public class Cuadrilla {

    private int numero;
    private String equipamiento;
    private String materiales;
    private boolean libre;

    private LiderCuadrilla lider;
    private List<Trabajador> trabajadores;

    public Cuadrilla() {
        trabajadores = new ArrayList<>();
    }

    public Cuadrilla(int numero,String equipamiento, String materiales) {

        this.numero = numero;
        this.equipamiento = equipamiento;
        this.materiales = materiales;
        
    }
    
    public void setLider(LiderCuadrilla lider){
        this.lider = lider;
    }
            
    public void ocupar() {
        System.out.println("Cuadrilla ocupada");
        this.libre = false;
    }

    public void liberar() {
        System.out.println("Cuadrilla liberada");
        this.libre = true;
    }

    public void agregarTrabajador(Trabajador trabajador) {
        trabajadores.add(trabajador);
    }

    public void quitarTrabajador(Trabajador trabajador) {
        trabajadores.remove(trabajador);
    }

    public List<Trabajador> getTrabajadores() {
        return trabajadores;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getEquipamiento() {
        return equipamiento;
    }

    public void setEquipamiento(String equipamiento) {
        this.equipamiento = equipamiento;
    }

    public String getMateriales() {
        return materiales;
    }

    public void setMateriales(String materiales) {
        this.materiales = materiales;
    }

    public boolean isLibre() {
        return libre;
    }

    public void setLibre(boolean libre) {
        this.libre = libre;
    }
    
    
}
