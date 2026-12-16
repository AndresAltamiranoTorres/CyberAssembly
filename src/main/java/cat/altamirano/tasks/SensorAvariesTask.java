package cat.altamirano.tasks;

import cat.altamirano.model.CentralSoldadura;

import java.util.Random;

public class SensorAvariesTask extends Thread {

    private final CentralSoldadura centralSoldadura;
    private final Random random;

    public SensorAvariesTask(CentralSoldadura centralSoldadura) {
        this.centralSoldadura = centralSoldadura;
        this.random = new Random();

        // Configuramos el sensor como hilo demonio.
        setDaemon(true);
    }

    @Override
    public void run() {

        while (true) {
            try {
                // Esperamos entre 3 y 6 segundos.
                Thread.sleep(3000 + random.nextInt(3000));

                // Elegimos una estación aleatoria.
                int numeroEstacion = random.nextInt(centralSoldadura.getNumEstaciones());

                // Generamos una avería.
                centralSoldadura.averiarEstacion(numeroEstacion);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
