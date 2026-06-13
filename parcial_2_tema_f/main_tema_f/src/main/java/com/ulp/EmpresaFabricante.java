/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulp;

/**
 *
 * @author esteb
 */
public class EmpresaFabricante {

    private String nombre;

    public EmpresaFabricante() {
    }

    public EmpresaFabricante(String nombre) {
        this.nombre = nombre;
    }

    public void enviarActualizacion() {
        System.out.println("Actualización enviada");
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
