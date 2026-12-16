package cat.altamirano.tasks;

import cat.altamirano.model.CentralSoldadura;
import cat.altamirano.model.CintaTransportadora;
import cat.altamirano.model.SupervisorCentral;
import cat.altamirano.model.TablaRegistradora;

public class RobotTask implements Runnable {

    private int idRobot;

    private final CintaTransportadora cinta;
    private final CentralSoldadura centralSoldadura;
    private final TablaRegistradora tablaRegistradora;
    private final SupervisorCentral supervisor;
    private int cochesFinalizados;


    public RobotTask(int idRobot, CintaTransportadora cinta, CentralSoldadura centralSoldadura,
                     TablaRegistradora tablaRegistradora, SupervisorCentral supervisor) {
        this.idRobot = idRobot;
        this.cinta = cinta;
        this.centralSoldadura = centralSoldadura;
        this.tablaRegistradora = tablaRegistradora;
        this.supervisor = supervisor;
        this.cochesFinalizados = 0;
    }

    @Override
    public void run() {

        while (true) {

            try {
                // 1. Comprobamos si hay una alerta activa
                supervisor.comprobarAlerta();

                // 2. Consumir una bateria de la cinta
                String bateria = cinta.consumirBaterias();

                // 3. Ocupar una estacion de soldadura
                int numeroEstacion = centralSoldadura.ocuparEstacion();

                try {
                    // Pausamos un rato para que se vea en las pruebas
                    Thread.sleep(2000);

                    // 4. Firmar certificado
                    tablaRegistradora.firmarCertificado();

                    // 5. Finalizar coche
                    cochesFinalizados++;

                    System.out.println("Robot " + idRobot +
                            " ha finalizado un coche.");
                } finally {
                    centralSoldadura.liberarEstacion(numeroEstacion);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    //Metodo

    public int getCochesFinalizados() {
        return cochesFinalizados;
    }

}
