
package com.example.casino.model;

public class Tipo {

    private int tipoId;
    private String tipoNombre;

    public Tipo() {
    }

    public Tipo(int tipoId, String tipoNombre) {
        this.tipoId = tipoId;
        this.tipoNombre = tipoNombre;
    }

    public int getTipoId() {
        return tipoId;
    }

    public void setTipoId(int tipoId) {
        this.tipoId = tipoId;
    }

    public String getTipoNombre() {
        return tipoNombre;
    }

    public void setTipoNombre(String tipoNombre) {
        this.tipoNombre = tipoNombre;
    }

    @Override
    public String toString() {
        return tipoNombre;
    }
}