package cat.altamirano.tasks;

import cat.altamirano.model.CentralSoldadura;

public class TecnicManteniment extends Thread {

    private final CentralSoldadura centralSoldadura;

    public TecnicManteniment(CentralSoldadura centralSoldada) {
        this.centralSoldadura = centralSoldada;
    }

    @Override
    public void run() {
        while (true) {
            try {
                // Revisamos todas las estaciones.
                for (int i = 0; i < centralSoldadura.getNumEstaciones(); i++) {

                    // Comprobamos si está averiada.
                    if (centralSoldadura.estaAveriada(i)) {
                        // Simulamos el tiempo de reparación.
                        Thread.sleep(1000);
                        // Reparamos la estación.
                        centralSoldadura.repararEstacion(i);
                    }
                }
                // Esperamos antes de volver a revisar.
                Thread.sleep(2000);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

}
