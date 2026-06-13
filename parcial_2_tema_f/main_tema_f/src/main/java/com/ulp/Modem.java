/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulp;

/**
 *
 * @author esteb
 */
public class Modem {

    private String serialNumber;
    private String marca;
    private double velocidad;
    private int puertosEthernet;
    private boolean puertoCoaxial;
    private String protocoloRed;
    private int nroLeds;
    private boolean firewall;
    private String estado;

    private DocumentoHardware documentoHardware;
    private DocumentoSoftware documentoSoftware;
    private EmpresaFabricante empresaFabricante;

    public Modem() {
    }

    public Modem(String serialNumber, String marca, double velocidad,int puertosEthernet, boolean puertoCoaxial,String protocoloRed, int nroLeds,boolean firewall, String estado,
    DocumentoHardware documentoHardware,DocumentoSoftware documentoSoftware) {

        this.serialNumber = serialNumber;
        this.marca = marca;
        this.velocidad = velocidad;
        this.puertosEthernet = puertosEthernet;
        this.puertoCoaxial = puertoCoaxial;
        this.protocoloRed = protocoloRed;
        this.nroLeds = nroLeds;
        this.firewall = firewall;
        this.estado = estado;
        this.documentoHardware = documentoHardware;
        this.documentoSoftware = documentoSoftware;
    }

    public void actualizarEstado(String estado) {
        this.estado = estado;
    }
}