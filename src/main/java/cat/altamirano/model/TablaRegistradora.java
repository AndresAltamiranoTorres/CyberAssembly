package cat.altamirano.model;

import java.util.concurrent.Semaphore;

/**
 * Gestiona la firma de certificados mediante un semáforo.
 * Utiliza un Semaphore con un único permiso para garantizar
 * que solamente un hilo pueda firmar un certificado a la vez.
 */
public class TablaRegistradora {

    private final Semaphore semaphore;

    /**
     * Inicializa la tabla registradora creando un semáforo
     * con un único permiso para controlar el acceso exclusivo.
     */
    public TablaRegistradora() {
        this.semaphore = new Semaphore(1);
    }


    /**
     * Realiza la firma de un certificado garantizando el acceso exclusivo.
     * El hilo solicita un permiso al semáforo antes de firmar.
     * Cuando termina la operación, libera el permiso mediante release()
     * para permitir que otro hilo pueda acceder.
     *
     * @throws InterruptedException si el hilo es interrumpido mientras
     *                              espera para obtener el permiso.
     */
    public void firmarCertificado() throws InterruptedException {

        semaphore.acquire();

        try {
            System.out.println("Firmando certificado...");
        } finally {
            semaphore.release();
        }
    }

}
