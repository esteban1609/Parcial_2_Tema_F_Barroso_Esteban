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
public class GerenciaGeneral {

    private List<Abonado> abonados;
    private List<SolicitudArreglo> solicitudes;
    private List<Cuadrilla> cuadrillas;
    private List<VisitaTecnica> visitas;

    public GerenciaGeneral() {
        abonados = new ArrayList<>();
        solicitudes = new ArrayList<>();
        cuadrillas = new ArrayList<>();
        visitas = new ArrayList<>();
    }

    public void listadoAbonados() {

        for (Abonado a : abonados) {
            System.out.println(a.getNombre());
        }

    }

    public void informesSolicitudesPorMarca() {

        System.out.println("Informe de solicitudes por marca");
    }

    public void informeCuadrillasOciosas() {

        System.out.println("Informe de cuadrillas ociosas");
    }

    public void visitasPorCuadrilla() {

        System.out.println("Listado de visitas por cuadrilla");
    }

    public void solicitudesSinVisita() {

        for (SolicitudArreglo s : solicitudes) {

            if (s.getVisitaTecnica() == null) {
                System.out.println("Solicitud sin visita");
            }
        }
    }

    public void trabajadoresPorCuadrilla() {

        System.out.println("Listado de trabajadores por cuadrilla");
        
        for (Cuadrilla c : cuadrillas) {
             System.out.println("Cuadrilla N° " + c.getNumero());
            for(Trabajador t : c.getTrabajadores()){
                System.out.println(t.getNombre());
            }}
    }

    public List<Abonado> getAbonados() {
        return abonados;
    }

    public List<SolicitudArreglo> getSolicitudes() {
        return solicitudes;
    }

    public List<Cuadrilla> getCuadrillas() {
        return cuadrillas;
    }

    public List<VisitaTecnica> getVisitas() {
        return visitas;
    }
}
