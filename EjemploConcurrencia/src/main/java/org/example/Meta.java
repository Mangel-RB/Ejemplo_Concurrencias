package org.example;

/**
 * @author manana
 **/
public class Meta {
    private int posicion = 0;

    public synchronized int llegarMeta(String nombre) { // synchronized para que no se den situaciones carrera (Más de un ganador).

        synchronized (this) {
            ++posicion;
            System.out.println(nombre + " ha llegado en la posición: " + posicion + ".");

            if (posicion == 1)
                System.out.println("\n\u001B[32m" + "¡" + nombre + " ha ganado la carrera!" + "\u001B[0m\n");
        }

        return posicion;
    }
}
