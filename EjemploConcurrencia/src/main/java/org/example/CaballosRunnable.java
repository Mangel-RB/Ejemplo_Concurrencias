package org.example;

/**
 * @author manana
 **/
public class CaballosRunnable implements Runnable{

    private final Meta meta;
    private final String nombre;

    public CaballosRunnable(String name, Meta meta) {
        this.nombre = name;
        this.meta = meta;
    }

    @Override
    public void run() {
//        Carrera.correr(nombre, meta);
        try {
            System.out.println(nombre + " ha comenzado la carrera " + Thread.currentThread().getName());
            for(int checkpoint = 1; checkpoint < 4; ++checkpoint){
                int tiempo = 100 + (int)(Math.random() * 413);
                Thread.sleep(tiempo);

                System.out.println(nombre + " completa el tramo: " + checkpoint +
                        " virtual: " + Thread.currentThread().isVirtual() + ".");
            }
            meta.llegarMeta(nombre);
        } catch (InterruptedException e) {
            System.err.println("Hubo un error: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}
