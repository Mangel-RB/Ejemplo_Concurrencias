package org.example;

/**
 * @author manana
 **/
public class CaballosThread extends Thread {

    private final Meta meta;

    public CaballosThread(String name, Meta meta) {
        super(name);
        this.meta = meta;
    }

    @Override
    public void run() {
        Carrera.correr(getName(), meta);
    }
}
