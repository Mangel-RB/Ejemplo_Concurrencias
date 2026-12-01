package org.example;

import java.util.Random;

/**
 * @author manana
 **/
public class Carrera {

    public static void correr(String nombre, Meta meta){

        try {
            for(int checkpoint = 1; checkpoint < 4; ++checkpoint){
                int tiempo = 100 + (int)(Math.random() * 413);
                Thread.sleep(tiempo);

                System.out.println(nombre + " completa el tramo: " + checkpoint + ".");
            }
            meta.llegarMeta(nombre);
        } catch (InterruptedException e) {
            System.err.println("Hubo un error: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}
