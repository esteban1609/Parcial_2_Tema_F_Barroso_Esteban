/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulp;

/**
 *
 * @author esteb
 */
public class DocumentoSoftware {

    private int codigo;
    private String versionDriver;
    private String urlDescarga;

    public DocumentoSoftware() {
    }

    public DocumentoSoftware(int codigo, String versionDriver, String urlDescarga) {
        this.codigo = codigo;
        this.versionDriver = versionDriver;
        this.urlDescarga = urlDescarga;
    }

    public void descargar() {
        System.out.println("Descargando driver...");
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getVersionDriver() {
        return versionDriver;
    }

    public void setVersionDriver(String versionDriver) {
        this.versionDriver = versionDriver;
    }

    public String getUrlDescarga() {
        return urlDescarga;
    }

    public void setUrlDescarga(String urlDescarga) {
        this.urlDescarga = urlDescarga;
    }
}
