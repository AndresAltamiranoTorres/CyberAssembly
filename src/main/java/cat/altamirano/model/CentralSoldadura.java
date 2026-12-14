package cat.altamirano.model;

import java.util.concurrent.Semaphore;

public class CentralSoldadura {

    /**
     * Creamos los atributos
     **/
    private final int numEstaciones;
    private final Semaphore semaphore;
    private final boolean[] estacionesOcupadas;

    /**
     * Creamos constructor
     **/
    public CentralSoldadura(int numEstaciones) {

        if (numEstaciones <= 0) {
            throw new IllegalArgumentException(
                    "Debe existir al menos una estación"
            );
        }

        this.numEstaciones = numEstaciones;
        this.semaphore = new Semaphore(numEstaciones);
        this.estacionesOcupadas = new boolean[numEstaciones];
    }

    // Metodos

    /**
     * Crea ocupacion de las estaciones
     */
    public int ocuparEstacion() throws InterruptedException {

        //Solicitamos un permiso al semaforo
        semaphore.acquire();

        //Protegemos el acceso a la array
        synchronized (estacionesOcupadas) {

            //Buscamos una estacion libre
            for (int i = 0; i < estacionesOcupadas.length; i++) {
                if (!estacionesOcupadas[i]) {
                    //Marcamos las estaciones ocupadas
                    estacionesOcupadas[i] = true;

                    //Devolvemos el numero de estacion
                    return i;
                }
            }

        }
        //Protejemos ante una incosistencia inesperada
        semaphore.release();

        throw new IllegalStateException("No hay estaciones disponibles");
    }


    /**
     * Devolvemos la Estacion
     */

    public void liberarEstacion(int numeroEstacion) {

        synchronized (estacionesOcupadas) {

            // Comprobamos que el número de estación sea válido
            if (numeroEstacion < 0 || numeroEstacion >= numEstaciones) {
                throw new IllegalArgumentException("Estación no válida");
            }

            // Comprobamos que esté ocupada
            if (!estacionesOcupadas[numeroEstacion]) {
                throw new IllegalStateException("La estación ya está libre");
            }

            // Liberamos la estación
            estacionesOcupadas[numeroEstacion] = false;
        }

        // Devolvemos el permiso al semáforo
        semaphore.release();
    }

}
