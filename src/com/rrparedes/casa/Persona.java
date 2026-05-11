package com.rrparedes.casa;

import com.rrparedes.patio.Perro;

public class Persona {
    private String nombre;
    private String apellido;
    private Gato gato; //relacion
    private Perro perro; //relacion

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Gato getGato() {
        return gato;
    }

    public Perro getPerro() {
        return perro;
    }

    public void setPerro(Perro perro) {
        this.perro = perro;
    }

    public void setGato(Gato gato) {
        this.gato = gato;



    }
}
