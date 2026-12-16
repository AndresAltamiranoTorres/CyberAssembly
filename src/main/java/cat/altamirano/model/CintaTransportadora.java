package cat.altamirano.model;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class CintaTransportadora {

    private final int capacidad;
    private final Queue<String> baterias;
    private final ReentrantLock lock;
    private final Condition cintaNoPlena;
    private final Condition cintaNoBuida;

    public CintaTransportadora(int capacidad) {

        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que 0");
        }

        this.capacidad = capacidad;
        this.baterias = new LinkedList<>();
        this.lock = new ReentrantLock();
        this.cintaNoPlena = this.lock.newCondition();
        this.cintaNoBuida = this.lock.newCondition();

    }

    /**
     * Introduce una batería en la cinta transportadora.
     * Si la cinta está llena, el hilo productor espera hasta que
     * haya espacio disponible. Una vez introducida la batería,
     * avisa a los consumidores de que la cinta ya no está vacía.
     *
     * @param bateria batería que se desea introducir en la cinta transportadora.
     * @throws InterruptedException si el hilo es interrumpido mientras espera
     *                              a que haya espacio disponible.
     */

    public void producirBaterias(String bateria) throws InterruptedException {
        lock.lock();

        try {

            while (baterias.size() >= capacidad) {
                cintaNoPlena.await(); // El productor espera hasta que haya espacio disponible en la cinta.
            }

            baterias.offer(bateria);
            cintaNoBuida.signal(); //El productor ha añadido una batería y avisa a un consumidor (robot).

        } finally {
            lock.unlock();
        }
    }


    /**
     * Extrae y devuelve una batería de la cinta transportadora.
     * Si la cinta está vacía, el hilo consumidor espera hasta que
     * haya una batería disponible. Una vez extraída, avisa a los
     * productores de que hay espacio libre en la cinta.
     *
     * @return batería extraída de la cinta transportadora.
     * @throws InterruptedException si el hilo es interrumpido mientras espera
     *                              a que haya una batería disponible.
     */
    public String consumirBaterias() throws InterruptedException {
        lock.lock();

        try {

            while (baterias.isEmpty()) {
                cintaNoBuida.await(); // El consumidor espera hasta que haya una batería disponible.
            }

            String bateria = baterias.poll();
            cintaNoPlena.signal(); //El consumidor ha retirado una batería y avisa a un productor (AGV).

            return bateria;

        } finally {
            lock.unlock();
        }
    }


    /**
     * Obtiene el número actual de baterías en la cinta.
     *
     * @return número de baterías disponibles.
     */
    public int getBateriasActuales() {
        lock.lock();

        try {
            return baterias.size();
        } finally {
            lock.unlock();
        }
    }

    /**
     * Obtiene la capacidad máxima de la cinta transportadora.
     *
     * @return capacidad máxima.
     */
    public int getCapacidad() {
        return capacidad;
    }

}
