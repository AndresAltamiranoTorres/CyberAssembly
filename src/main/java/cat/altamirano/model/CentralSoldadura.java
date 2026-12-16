package cat.altamirano.model;

import java.util.concurrent.Semaphore;

public class CentralSoldadura {

    /**
     * Creamos los atributos
     **/
    private final int numEstaciones;
    private final Semaphore semaphore;
    private final boolean[] estacionesOcupadas;
    private final boolean[] estacionesAveriadas;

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
        this.estacionesAveriadas = new boolean[numEstaciones];
    }

    // Metodos

    /**
     * Permite a un robot ocupar una estación libre y sin averías.
     *
     * @return número de la estación ocupada.
     * @throws InterruptedException si el hilo es interrumpido mientras espera.
     */
    public int ocuparEstacion() throws InterruptedException {

        while (true) {
            // Solicitamos un permiso al semáforo.
            semaphore.acquire();
            synchronized (estacionesOcupadas) {
                // Buscamos una estación libre y que no esté averiada.
                for (int i = 0; i < estacionesOcupadas.length; i++) {

                    if (!estacionesOcupadas[i] && !estacionesAveriadas[i]) {
                        estacionesOcupadas[i] = true;
                        return i;
                    }
                }
            }

            // Devolvemos el permiso si no encontramos estación.
            semaphore.release();
            // Esperamos un segundo antes de volver a intentarlo.
            Thread.sleep(1000);
        }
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


    /**
     * Avería una estación de soldadura.
     *
     * @param numeroEstacion número de estación que se avería.
     */
    public void averiarEstacion(int numeroEstacion) {

        synchronized (estacionesOcupadas) {

            if (numeroEstacion < 0 || numeroEstacion >= numEstaciones) {
                throw new IllegalArgumentException("Estación no válida");
            }

            estacionesAveriadas[numeroEstacion] = true;
        }

        System.out.println("¡Avería en la estación " + numeroEstacion + "!");
    }

    /**
     * Repara una estación de soldadura.
     *
     * @param numeroEstacion número de estación que se repara.
     */
    public void repararEstacion(int numeroEstacion) {

        synchronized (estacionesOcupadas) {

            if (numeroEstacion < 0 || numeroEstacion >= numEstaciones) {
                throw new IllegalArgumentException("Estación no válida");
            }

            estacionesAveriadas[numeroEstacion] = false;
        }

        System.out.println("Estación " + numeroEstacion + " reparada.");
    }

    /**
     * Obtiene el número de estaciones averiadas.
     *
     * @return número de estaciones averiadas.
     */
    public int getEstacionesAveriadas() {

        int averiadas = 0;

        synchronized (estacionesOcupadas) {
            for (boolean averiada : estacionesAveriadas) {
                if (averiada) {
                    averiadas++;
                }
            }
        }

        return averiadas;
    }

    /**
     * Comprueba si una estación está averiada.
     *
     * @param numeroEstacion número de estación que queremos consultar.
     * @return true si está averiada, false si funciona correctamente.
     */
    public boolean estaAveriada(int numeroEstacion) {

        synchronized (estacionesOcupadas) {

            if (numeroEstacion < 0 || numeroEstacion >= numEstaciones) {
                throw new IllegalArgumentException("Estación no válida");
            }

            return estacionesAveriadas[numeroEstacion];
        }
    }


    /**
     * Obtiene el número de estaciones de soldadura que están ocupadas.
     *
     * @return número de estaciones ocupadas.
     */
    public int getEstacionesOcupadas() {
        int ocupadas = 0;

        synchronized (estacionesOcupadas) {
            for (boolean ocupada : estacionesOcupadas) {
                if (ocupada) {
                    ocupadas++;
                }
            }
        }

        return ocupadas;
    }

    /**
     * Obtiene el número total de estaciones de soldadura.
     *
     * @return número total de estaciones.
     */
    public int getNumEstaciones() {
        return numEstaciones;
    }

}