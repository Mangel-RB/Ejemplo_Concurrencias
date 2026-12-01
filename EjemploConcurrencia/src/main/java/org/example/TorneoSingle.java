package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @author manana
 **/
public class TorneoSingle {

    public static void comenzarTorneo() throws InterruptedException {
        Meta meta = new Meta();

        /*
         * Crea un único hilo que:
         * 1. Las tareas son secuenciales según el orden de envío.
         * 2. Al utilizar un proceso secuencial no genera errores de concurrencias (no necesitas herramientas de concurrencia).
         * */

        ExecutorService orquestador = Executors.newSingleThreadExecutor();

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
