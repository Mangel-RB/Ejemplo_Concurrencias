package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @author manana
 **/
public class TorneoVirtual {

    public static void comenzarTorneo() throws InterruptedException, ExecutionException {

        Meta meta = new Meta();

        /*
        * En lugar de utilizar un conjunto de hilos de la plataforma, crea un hilo virtual por cada tarea.
         */
        ExecutorService orchestator = Executors.newVirtualThreadPerTaskExecutor();
        ExecutorService exec = Executors.newCachedThreadPool();

        List<Callable<String>> caravanaVirtual = new ArrayList<>();
        List<Callable<String>> caravanaReal = new ArrayList<>();

        for (int i = 0; i <= 50; i++) {
            if (i%2==0) caravanaVirtual.add(new CaballosCallable(NombresCaballos.NOMBRES.get(i), meta));
            else  caravanaReal.add(new CaballosCallable(NombresCaballos.NOMBRES.get(i), meta));
        }

        exec.invokeAll(caravanaReal);
        orchestator.invokeAll(caravanaVirtual);

        if(orchestator.isTerminated() && exec.isTerminated() ) {
            orchestator.shutdown();
            exec.shutdown();
        }

//        Thread.sleep(5000);
        /*orchestator.shutdownNow() // Lista de runnables "pendientes"
                .forEach(r -> orchestator.execute(r));*/

        /*List<Runnable> pendientes = orchestator.shutdownNow();
        pendientes.forEach(r -> orchestator.execute(r));*/
    }
}
