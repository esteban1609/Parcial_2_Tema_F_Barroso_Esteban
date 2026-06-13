/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulp;

/**
 *
 * @author esteb
 */
import java.time.LocalDate;

public class SolicitudArreglo {

    private int codInf;
    private LocalDate fechaInforme;
    private String problema;
    private int codigoUrgencia;

    private Abonado abonado;
    private Modem modem;
    private VisitaTecnica visitaTecnica;

    public SolicitudArreglo() {
    }

    public SolicitudArreglo(int codInf,LocalDate fechaInforme,String problema,int codigoUrgencia) {

        this.codInf = codInf;
        this.fechaInforme = fechaInforme;
        this.problema = problema;
    }

    public void generarSolicitud() {
        System.out.println("Solicitud generada");
    }

    public boolean existePendiente() {
        return visitaTecnica != null;
    }

    public int getCodInf() {
        return codInf;
    }

    public void setCodInf(int codInf) {
        this.codInf = codInf;
    }

    public LocalDate getFechaInforme() {
        return fechaInforme;
    }

    public void setFechaInforme(LocalDate fechaInforme) {
        this.fechaInforme = fechaInforme;
    }

    public String getProblema() {
        return problema;
    }

    public void setProblema(String problema) {
        this.problema = problema;
    }

    public int getCodigoUrgencia() {
        return codigoUrgencia;
    }

    public void setCodigoUrgencia(int codigoUrgencia) {
        this.codigoUrgencia = codigoUrgencia;
    }

    public Abonado getAbonado() {
        return abonado;
    }

    public void setAbonado(Abonado abonado) {
        this.abonado = abonado;
    }

    public Modem getModem() {
        return modem;
    }

    public void setModem(Modem modem) {
        this.modem = modem;
    }

    public VisitaTecnica getVisitaTecnica() {
        return visitaTecnica;
    }

    public void setVisitaTecnica(VisitaTecnica visitaTecnica) {
        this.visitaTecnica = visitaTecnica;
    }
    
}
