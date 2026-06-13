/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulp;

/**
 *
 * @author esteb
 */
public class Abonado {

    // Parte del sistema
    private int numeroAbonado;
    private String nombre;
    private String celular;
    private String mail;
    private boolean debitoAutomatico;
    private Domicilio domicilio;

    // Parte del ejercicio JUnit
    private int password;

    public Abonado() {
    }

    public Abonado(int numeroAbonado, String nombre, String celular,String mail, boolean debitoAutomatico,Domicilio domicilio) {

        this.numeroAbonado = numeroAbonado;
        this.nombre = nombre;
        this.celular = celular;
        this.mail = mail;
        this.debitoAutomatico = debitoAutomatico;
        this.domicilio = domicilio;
    }
    
    //constructor para el Test
    public Abonado(String nombre, int password) {
    this.nombre = nombre;
    this.password = password;
}

    public void registrar() {
        System.out.println("Abonado registrado");
    }

    public void informarModemRoto() {
        System.out.println("Modem reportado");
    }

    // Métodos para JUnit

    public boolean validarIngreso(int psw) {
        return this.password == psw;
    }

    public void cambioPassword(String newPass) {
        this.password = Integer.parseInt(newPass);
    }

    public void delay(int mili) {
        try {
            Thread.sleep(mili);
        } catch (InterruptedException e) {
            System.out.println("Delay de " + mili + " milisegundos");
        }
    }

    public boolean abonadosDiferentes(Abonado c2) {
        return !this.equals(c2);
    }

    // Getters y Setters

    public int getNumeroAbonado() {
        return numeroAbonado;
    }

    public void setNumeroAbonado(int numeroAbonado) {
        this.numeroAbonado = numeroAbonado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public boolean isDebitoAutomatico() {
        return debitoAutomatico;
    }

    public void setDebitoAutomatico(boolean debitoAutomatico) {
        this.debitoAutomatico = debitoAutomatico;
    }

    public Domicilio getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(Domicilio domicilio) {
        this.domicilio = domicilio;
    }

    public int getPassword() {
        return password;
    }

    public void setPassword(int password) {
        this.password = password;
    }
}
