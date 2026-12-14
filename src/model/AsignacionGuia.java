/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Catalina García Santana
 */
public class AsignacionGuia implements Registrable {
    private String sector;

    public AsignacionGuia(String sector) {
        this.sector = sector;
    }
    
    public String getSector() { return sector; }

    @Override
    public String mostrarResumen() {
        return "[ASIGNACIÓN GUÍA] Sector: " + sector;
    }
}

