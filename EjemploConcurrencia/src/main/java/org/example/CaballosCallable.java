package org.example;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.Callable;

/**
 * @author manana
 **/

public class CaballosCallable implements Callable<String> {

    private final Meta meta;
    private final String nombre;

    public CaballosCallable(String name, Meta meta) {
        this.nombre = name;
        this.meta = meta;
    }

    @Override
    public String call() {
//        Carrera.correr(nombre, meta);

        Instant start = Instant.now();

        try {
            System.out.println(nombre + " ha comenzado la carrera " + Thread.currentThread().getName());
            for(int checkpoint = 1; checkpoint < 4; ++checkpoint){
                int tiempo = 100 + (int)(Math.random() * 413);
                Thread.sleep(tiempo);

                System.out.println(nombre + " completa el tramo: " + checkpoint +
                        " virtual: " + Thread.currentThread().isVirtual() + ".");
            }
            meta.llegarMeta(nombre);
        } catch (InterruptedException e) {
            System.err.println("Hubo un error: " + e.getMessage());
            Thread.currentThread().interrupt();
        }

        Instant end = Instant.now();

        Duration duration = Duration.between(start, end);

        return nombre + " ha tardado " + (double)(duration.toMillis())/1000 + " s.";
    }
}
