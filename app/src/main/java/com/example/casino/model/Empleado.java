package com.example.casino.model;

public class Empleado {

    private String documento;
    private String nombre;
    private String contraseña;
    private boolean activo;
    private String lugar;

    public Empleado() {
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContraseña() {
        return contraseña;
    }



    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public boolean isActivo(){
        return activo;
    }

    public void setActivo(boolean activo){
        this.activo = activo;
    }

    public String getLugar(){
        return lugar;
    }

    public void setLugar( String lugar){
        this.lugar = lugar;
    }
}