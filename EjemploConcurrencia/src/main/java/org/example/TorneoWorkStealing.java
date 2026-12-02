package org.example;

import java.util.List;
import java.util.concurrent.*;

/**
 * @author manana
 **/
public class TorneoWorkStealing {

    // Opción 1
    public static void comenzarTorneo() throws ExecutionException, InterruptedException {
        Meta meta = new Meta();

        /*
        * Esta variante hace que los 'workers' redistribuyan las tareas pendientes en hilos disponibles para reducir los tiempos de inactividad.
        * (ForkJoinPool)
         */

        ExecutorService orchestator = Executors.newWorkStealingPool(5);


        Future<String> caballo1 = orchestator.submit(new CaballosCallable("Victorioso", meta));
        Future<String> caballo2 = orchestator.submit(new CaballosCallable("Penélope", meta));
        Future<String> caballo3 = orchestator.submit(new CaballosCallable("Lupita", meta));
        Future<String> caballo4 = orchestator.submit(new CaballosCallable("Extraño", meta));
        Future<String> caballo5 = orchestator.submit(new CaballosCallable("Odin", meta));

        List<String> cronoLog = List.of(
        caballo1.get(),
        caballo2.get(),
        caballo3.get(),
        caballo4.get(),
        caballo5.get());

        cronoLog.forEach(System.err::println);
        orchestator.awaitTermination(7, TimeUnit.SECONDS); // Espera 7 segs. para terminar el proceso, quien no llegue no acaba.
    }

    // Opción 2
    public static void comenzarTorneo(int n) throws  ExecutionException, InterruptedException{
        Meta meta = new Meta();

        ExecutorService orchestator = Executors.newWorkStealingPool(n);

        /*
         *Consideraciones importantes:
         * Es especialmente interesante para tareas intensivas en CPU y algoritmos que subdividen el trabajo.
         * El paralelismo indicado no equivale necesariamente a un límite estricto de hilos.
         * No garantiza el orden de ejecución de las tareas.
         */

        List<Callable<String>> caravana = List.of(
                new CaballosCallable("Victorioso", meta),
                new CaballosCallable("Penélope", meta),
                new CaballosCallable("Lupita", meta),
                new CaballosCallable("Extraño", meta),
                new CaballosCallable("Odin", meta)
        );

        List<Future<String>> cronoLog = orchestator.invokeAll(caravana);

        cronoLog.forEach(f -> {
            if(f.isDone()) {
                try {
                    System.err.println(f.get());
                } catch (InterruptedException | ExecutionException e) {
                    e.printStackTrace();
                }
            }});
        orchestator.awaitTermination(7, TimeUnit.SECONDS); // Espera 7 segs. para terminar el proceso, quien no llegue no acaba.
    }

    // Opción 3
    public static void comenzarTorneo(int n, String txt) throws ExecutionException, InterruptedException {
        Meta meta = new Meta();

        ExecutorService orchestator = Executors.newWorkStealingPool(n);

        /*
        *Consideraciones importantes:
        * Es especialmente interesante para tareas intensivas en CPU y algoritmos que subdividen el trabajo.
        * El paralelismo indicado no equivale necesariamente a un límite estricto de hilos.
        * No garantiza el orden de ejecución de las tareas.
         */

        CompletionService<String> fotoFinish = new ExecutorCompletionService<String>(orchestator);

        List<Callable<String>> caravana = List.of(
        new CaballosCallable("Victorioso", meta),
        new CaballosCallable("Penélope", meta),
        new CaballosCallable("Lupita", meta),
        new CaballosCallable("Extraño", meta),
        new CaballosCallable("Odin", meta)
        );

        caravana.forEach(fotoFinish::submit);

        for(int i = 0; i < caravana.size(); ++i){
            Future<String> siguienteLlegada = fotoFinish.take(); // .take() bloquea el hilo hasta que el siguiente tarea termine.
            System.err.println(txt + " " + (i + 1) + " " + siguienteLlegada.get());
        }

        orchestator.awaitTermination(7, TimeUnit.SECONDS); // Espera 7 segs. para terminar el proceso, quien no llegue no acaba.
    }
}
