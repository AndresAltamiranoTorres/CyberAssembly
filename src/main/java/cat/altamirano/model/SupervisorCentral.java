package cat.altamirano.model;

public class SupervisorCentral {

    private boolean alertaActiva;

    public SupervisorCentral() {
        this.alertaActiva = false;
    }

    //Metodos

    /**
     * Comprueba si existe una alerta activa en el supervisor.
     * Mientras la alerta esté activa, el hilo queda esperando mediante
     * wait() hasta que el supervisor resuelva la situación y notifique
     * a los hilos que están esperando.
     *
     * @throws InterruptedException si el hilo es interrumpido mientras
     *                              espera a que se resuelva la alerta.
     */
    public synchronized void comprobarAlerta() throws InterruptedException {

        // Comprueba si hay una alerta activa.
        while (alertaActiva) {
            // Hace esperar al hilo mientras la alerta esté activa.
            wait();
        }
    }

    /**
     * Activa la alerta de emergencia por sobrecalentamiento.
     * Cambia el estado de la alerta a true e informa mediante
     * un mensaje por consola de que existe una situación de emergencia.
     */
    public synchronized void activarAlerta() {
        // Activa la alerta.
        alertaActiva = true;
        System.out.println("¡ALERTA! Sobrecalentamiento");
    }


    /**
     * Desactiva la alerta de emergencia una vez solucionado el problema.
     * Cambia el estado de la alerta a false y utiliza notifyAll()
     * para despertar a todos los hilos que están esperando a que
     * se resuelva la emergencia.
     */
    public synchronized void solucionarAlerta() {
        // Desactiva la alerta.
        alertaActiva = false;
        //Notifica a todos para que continuen.
        notifyAll();
        System.out.println("¡Alerta resuelta! Los robots pueden continuar.");
    }


}
