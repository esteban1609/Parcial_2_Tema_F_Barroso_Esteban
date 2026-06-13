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
public class DepartamentoProblemasTecnicos {

    private List<SolicitudArreglo> solicitudes;
    private List<VisitaTecnica> visitas;

    public DepartamentoProblemasTecnicos() {
        solicitudes = new ArrayList<>();
        visitas = new ArrayList<>();
    }

    public SolicitudArreglo buscarSolicitud(int codigo) {

        for (SolicitudArreglo s : solicitudes) {

            if (s.getCodInf() == codigo) {
                return s;
            }

        }

        return null;
    }

    public void generarSolicitud(SolicitudArreglo solicitud) {
        solicitudes.add(solicitud);
        System.out.println("Solicitud generada");
    }

    public void generarVisita(VisitaTecnica visita) {
        visitas.add(visita);
        System.out.println("Visita técnica generada");
    }

    public List<SolicitudArreglo> getSolicitudes() {
        return solicitudes;
    }

    public void setSolicitudes(List<SolicitudArreglo> solicitudes) {
        this.solicitudes = solicitudes;
    }

    public List<VisitaTecnica> getVisitas() {
        return visitas;
    }

    public void setVisitas(List<VisitaTecnica> visitas) {
        this.visitas = visitas;
    }
}
