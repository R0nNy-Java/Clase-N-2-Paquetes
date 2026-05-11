package com.rrparedes.inicio;
import com.rrparedes.casa.*; //Importa todas las calses en una soa linea
import com.rrparedes.casa.Persona;
import com.rrparedes.patio.Perro;

public class MainPaquetes {
    static void main() {
        com.rrparedes.casa.Persona p1 = new com.rrparedes.casa.Persona();
        Persona p2 = new Persona();

        p1.setNombre("Rony");
        p1.setApellido("Paredes");


        Gato gaturro = new Gato();
        gaturro.setNombre("Gaturro");
        gaturro.setRaza("Amarillo");

        Perro perro1 = new Perro();
        perro1.setNombre("Pepito");
        perro1.setRaza("Labrador");

        p1.setGato(gaturro);
        p1.setPerro(perro1);


        System.out.println("Persona: [" + p1.getNombre() + "] | [Apellido: " + p1.getApellido() + "] | [Gato:" + gaturro.getNombre() + "] " + "| [Raza: " + gaturro.getRaza() +"] | [Perro: " +perro1.getNombre() + "]");


    }
}
