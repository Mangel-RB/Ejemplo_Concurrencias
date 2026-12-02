package org.example;

import java.util.concurrent.*;

/**
 * @author manana
 **/
public class TorneoSchedule {

    public static void comenzarTorneo() throws InterruptedException{

        Meta meta = new Meta();

        /*
         * Permite programar tareas para que se ejecuten después de un determinado tiempo o de forma periódica.
         * Caso 1: schedule() -> Ejecuta una tarea después de un retraso (delay).
         */

//        ScheduledExecutorService orchestrator = Executors.newScheduledThreadPool(4);
        var orchestrator = Executors.newScheduledThreadPool(4); // Usando var queda más limpio, ya que si no es redundante y queda una línea muy larga.

        System.out.println("Preparados para comenzar la carrera.");

        orchestrator.schedule(new CaballosRunnable("Viento", meta), 0, TimeUnit.SECONDS);
        orchestrator.schedule(new CaballosRunnable("Abril", meta), 2, TimeUnit.SECONDS);
        orchestrator.schedule(new CaballosRunnable("Mandril", meta), 4, TimeUnit.SECONDS);
        orchestrator.schedule(new CaballosRunnable("Estopa", meta), 6, TimeUnit.SECONDS);
        orchestrator.schedule(new CaballosRunnable("Lobo", meta), 8, TimeUnit.SECONDS);

        orchestrator.shutdown();
    }

    //FixedRate
    public static void comenzarTorneo(int delay, int intervalo) throws InterruptedException, ExecutionException {

        Meta meta = new Meta();

        /*
         * Permite programar tareas para que se ejecuten después de un determinado tiempo o de forma periódica.
         * Caso 2: scheduleFixedRate() -> Ejecuta una tarea después de un retraso y la repite con un intervalo de tiempo.
         */

        var orchestrator = Executors.newScheduledThreadPool(4);

        System.out.println("Preparados para comenzar la carrera.");

        ScheduledFuture<?> emisionDiferida = orchestrator.scheduleAtFixedRate(
                () -> System.err.println("Manolo Lama: ¡La carrera continúa!")
                , delay
                , intervalo
                , TimeUnit.MILLISECONDS
        );

        Future<?> caballo1 = orchestrator.submit(new CaballosRunnable("Viento", meta));
        Future<?> caballo2 = orchestrator.submit(new CaballosRunnable("Abril", meta));
        Future<?> caballo3 = orchestrator.submit(new CaballosRunnable("Mandril", meta));
        Future<?> caballo4 = orchestrator.submit(new CaballosRunnable("Estopa", meta));
        Future<?> caballo5 = orchestrator.submit(new CaballosRunnable("Lobo", meta));

        caballo1.get();
        caballo2.get();
        caballo3.get();
        caballo4.get();
        caballo5.get();

        emisionDiferida.cancel(false); // Para que no interrumpa el proceso.
        orchestrator.shutdown();
    }

    //FixedDelay
    public static void comenzarTorneo(int delay, int intervalo, int threads) throws InterruptedException, ExecutionException {

        Meta meta = new Meta();

        /*
         * Permite programar tareas para que se ejecuten después de un determinado tiempo o de forma periódica.
         * Caso 3: ...
         */

        var orchestrator = Executors.newScheduledThreadPool(threads);

        System.out.println("Preparados para comenzar la carrera.");

        ScheduledFuture<?> emisionDiferida = orchestrator.scheduleWithFixedDelay(
                () -> System.err.println("Manolo Lama: ¡La carrera continúa!")
                , delay
                , intervalo
                , TimeUnit.MILLISECONDS
        );

        Future<?> caballo1 = orchestrator.submit(new CaballosRunnable("Viento", meta));
        Future<?> caballo2 = orchestrator.submit(new CaballosRunnable("Abril", meta));
        Future<?> caballo3 = orchestrator.submit(new CaballosRunnable("Mandril", meta));
        Future<?> caballo4 = orchestrator.submit(new CaballosRunnable("Estopa", meta));
        Future<?> caballo5 = orchestrator.submit(new CaballosRunnable("Lobo", meta));

        caballo1.get();
        caballo2.get();
        caballo3.get();
        caballo4.get();
        caballo5.get();

        emisionDiferida.cancel(false); // Para que no interrumpa el proceso.
        orchestrator.shutdown();
    }

}
