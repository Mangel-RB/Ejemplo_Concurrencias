package org.example;

/**
 * @author manana
 **/
public class TorneosSync {

    public static void comenzarTorneo() throws InterruptedException {
        Meta meta = new Meta();
        CaballosThread c1 = new CaballosThread("Rocinante", meta);
        CaballosThread c2 = new CaballosThread("Sombragris", meta);
        Thread c3 = new Thread(new CaballosRunnable("Vicente", meta));
        Thread c4 = new Thread(new CaballosRunnable("Teresa", meta));


        System.out.println("\u001B[1m¡Comienza la carrera!\u001B[0m\n");

        Thread[] caballos = {c1,c2,c3,c4};

        for(int i = 0; i < caballos.length; ++i){
            caballos[i].start(); // Iniciar la carrera.
        }

        for(int i = 0; i < caballos.length; ++i){
            caballos[i].join(); // Espera a que se ejecuten.
        }

        /*c1.start();
        c2.start();
        c3.start();
        c4.start();
        c1.join();
        c2.join();
        c3.join();
        c4.join();*/

        System.out.println("\n\u001B[1m¡Carrera finalizada!\u001B[0m");
    }
}
