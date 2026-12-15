
package com.example.casino.model;

import net.sourceforge.jtds.jdbc.DateTime;

import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;

public class RegistroCasino {

    private String documento;
    private String nombre;
    private String estado;
    private int tipoId;
    private String lugar;
    private Date fecha;
    private String hora;
    private String tipoNombre;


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

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getTipoId() {
        return tipoId;
    }

    public void setTipoId(int tipoId) {
        this.tipoId = tipoId;
    }

    public String getLugar(){
        return lugar;
    }

    public void setLugar(String lugar){
        this.lugar = lugar;
    }


    public Date getFecha(){
        return fecha;
    }
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }


    public void setHora(String hora) {
        this.hora = hora;
    }

    public void setTipoNombre(String tipoNombre){
        this.tipoNombre = tipoNombre;
    }
    public String getTipoNombre(){
        return tipoNombre;
    }
}