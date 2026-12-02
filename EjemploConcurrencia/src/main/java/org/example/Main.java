package org.example;

import java.sql.Array;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutionException;

/**
 * @author manana
 **///TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        try {
//            TorneosSync.comenzarTorneo();
//            new TorneoCached().comenzarTorneo();
//            TorneoFixed.comenzarTorneo(13);
//            TorneoSchedule.comenzarTorneo();
//            TorneoSchedule.comenzarTorneo(0, 1000);
//            TorneoSchedule.comenzarTorneo(0, 1000, 5);
//            TorneoWorkStealing.comenzarTorneo();
//            TorneoWorkStealing.comenzarTorneo(4);
//            TorneoWorkStealing.comenzarTorneo(5, "Posición");
//            TorneoVirtual.comenzarTorneo();
            CyclicBarrier barrier = new CyclicBarrier(13, () -> System.out.println("Todos preparados."));
            TorneoFixed.comenzarTorneo(13, barrier);
        } catch (InterruptedException /*| ExecutionException*/ e) {
            System.err.println("Error de sincronización " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}
