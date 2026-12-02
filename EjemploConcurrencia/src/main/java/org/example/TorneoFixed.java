package org.example;

import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @author manana
 **/
public class TorneoFixed {

    public static void comenzarTorneo(int n) throws InterruptedException {

        Meta meta = new Meta();

        /*
         * Crea un Pool de hilos que:
         * 1. Tiene n hilos que pasas por argumentos.
         * 2. Cuando todos los hilos están ocupados, las tareas están en cola hasta que hay un hilo disponible.
         * */

        ExecutorService orquestador = Executors.newFixedThreadPool(n);

        orquestador.execute(new CaballosRunnable("Ayudante de Santa Claus", meta));
        orquestador.execute(new CaballosRunnable("Xavi", meta));
        orquestador.execute(new CaballosRunnable("Mangüel", meta));
        orquestador.execute(new CaballosRunnable("Mist", meta));
        orquestador.execute(new CaballosRunnable("Rayo", meta));
        orquestador.execute(new CaballosRunnable("McQueen", meta));
        orquestador.execute(new CaballosRunnable("Peter", meta));
        orquestador.execute(new CaballosRunnable("Denis", meta));
        orquestador.execute(new CaballosRunnable("Nublina", meta));
        orquestador.execute(new CaballosRunnable("Rapapolvo", meta));
        orquestador.execute(new CaballosRunnable("Flipao", meta));
        orquestador.execute(new CaballosRunnable("Abejonejo", meta));
        orquestador.execute(new CaballosRunnable("Main", meta));

        orquestador.shutdown();
    }

    public static void comenzarTorneo(int n, CyclicBarrier barrier) throws InterruptedException {

        Meta meta = new Meta();

        /*
         * Crea un Pool de hilos que:
         * 1. Tiene n hilos que pasas por argumentos.
         * 2. Cuando todos los hilos están ocupados, las tareas están en cola hasta que hay un hilo disponible.
         * */

        ExecutorService orquestador = Executors.newFixedThreadPool(n);

        orquestador.execute(new CaballosBarrier("Ayudante de Santa Claus", meta, barrier));
        orquestador.execute(new CaballosBarrier("Xavi", meta, barrier));
        orquestador.execute(new CaballosBarrier("Mangüel", meta, barrier));
        orquestador.execute(new CaballosBarrier("Mist", meta, barrier));
        orquestador.execute(new CaballosBarrier("Rayo", meta, barrier));
        orquestador.execute(new CaballosBarrier("McQueen", meta, barrier));
        orquestador.execute(new CaballosBarrier("Peter", meta, barrier));
        orquestador.execute(new CaballosBarrier("Denis", meta, barrier));
        orquestador.execute(new CaballosBarrier("Nublina", meta, barrier));
        orquestador.execute(new CaballosBarrier("Rapapolvo", meta, barrier));
        orquestador.execute(new CaballosBarrier("Flipao", meta, barrier));
        orquestador.execute(new CaballosBarrier("Abejonejo", meta, barrier));
        orquestador.execute(new CaballosBarrier("Main", meta, barrier));

        orquestador.shutdown();
    }

}
