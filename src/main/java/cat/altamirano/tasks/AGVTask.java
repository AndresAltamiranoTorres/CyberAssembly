package cat.altamirano.tasks;

import cat.altamirano.model.CintaTransportadora;

import java.util.concurrent.atomic.AtomicInteger;

public class AGVTask implements Runnable {


    private final int idAgv;
    private final CintaTransportadora cinta;
    private final AtomicInteger bateriasProducidas = new AtomicInteger(0);

    public AGVTask(int idAgv, CintaTransportadora cinta) {
        this.idAgv = idAgv;
        this.cinta = cinta;
    }


    @Override
    public void run() {

        while (true) {

            try {
                // 1. Creamos una bateria
                String bateria = "Bateria " + idAgv;

                // 2. Depositarla en la cinta
                cinta.producirBaterias(bateria);
                bateriasProducidas.incrementAndGet();

                // 3. Esperamos un tiempo (1 Segundos)
                Thread.sleep(500);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }

        }
    }

    //Metodo
    public int getBateriasProducidas() {
        return bateriasProducidas.get();
    }

}
