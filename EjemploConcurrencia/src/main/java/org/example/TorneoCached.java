package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @author manana
 **/
public class TorneoCached {

    public static void comenzarTorneo() throws InterruptedException {
        Meta meta = new Meta();

        /*
        * Crea un Pool de hilos que:
        * 1. Crea nuevos hilos bajo demanda.
        * 2. Reutiliza los hilos cuando quedan disponibles.
        * 3. Eliminan los hilos que quedan inactivos durante 60 sgs.
        * 4. NO establece un límite fijo de hilos.
        * */

        ExecutorService orquestador = Executors.newCachedThreadPool();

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
}
