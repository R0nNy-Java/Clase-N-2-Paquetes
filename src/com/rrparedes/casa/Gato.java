package com.rrparedes.casa;

public class Gato {
    private String nombre;
    private String raza;


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String maullar (){
        return "Miauuuuu";
    }
}
