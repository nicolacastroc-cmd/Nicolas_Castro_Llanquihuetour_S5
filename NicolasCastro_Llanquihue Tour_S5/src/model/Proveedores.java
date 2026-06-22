/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author NICO
 */
public class Proveedores {
        private String identidicacion;
        private String nombre;
        private String servicio;

    public Proveedores() {
    }
        
    public Proveedores(String identidicacion, String nombre, String servicio) {
        this.identidicacion = identidicacion;
        this.nombre = nombre;
        this.servicio = servicio;
    }

    public String getIdentidicacion() {
        return identidicacion;
    }

    public void setIdentidicacion(String identidicacion) {
        this.identidicacion = identidicacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    @Override
    public String toString() {
        return "Proveedores{" + "identidicacion=" + identidicacion + ", nombre=" + nombre + ", servicio=" + servicio + '}';
    }
    
}
