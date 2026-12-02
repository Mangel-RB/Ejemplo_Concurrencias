package org.example;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

/**
 * @author manana
 **/
public class CaballosBarrier implements Runnable {

    private final Meta meta;
    private final String nombre;
    private final CyclicBarrier barrier;

    public CaballosBarrier(String name, Meta meta, CyclicBarrier barrier) {
        this.nombre = name;
        this.meta = meta;
        this.barrier = barrier;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(500 + (int) (Math.random() * 1237));
            System.out.println(nombre + " se está preparando.");

            barrier.await();

            System.out.println(nombre + " ha comenzado la carrera " + Thread.currentThread().getName());
            for(int checkpoint = 1; checkpoint < 4; ++checkpoint){
                int tiempo = 100 + (int)(Math.random() * 413);
                Thread.sleep(tiempo);

                System.out.println(nombre + " completa el tramo: " + checkpoint +
                        " virtual: " + Thread.currentThread().isVirtual() + ".");
            }
            meta.llegarMeta(nombre);
        } catch (InterruptedException | BrokenBarrierException e) {
            System.err.println("Hubo un error: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}
