/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulp;

/**
 *
 * @author esteb
 */
public class LiderCuadrilla extends Trabajador {

    public LiderCuadrilla() {
    }

    public LiderCuadrilla(int id,String nombre,String puesto,boolean libre) {

        super(id, nombre, puesto, libre);
    }

    public void recibirRecordatorio() {
        System.out.println("Recordatorio recibido");
    }

    public void informarReparacion() {
        System.out.println("Reparación informada");
    }
}
