package org.example;

import java.sql.Array;

/**
 * @author manana
 **///TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        try {
//            TorneosSync.comenzarTorneo();
//            new TorneoCached().comenzarTorneo();
            TorneoFixed.comenzarTorneo(13);
        } catch (InterruptedException e) {
            System.err.println("Error de sincronización " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}
