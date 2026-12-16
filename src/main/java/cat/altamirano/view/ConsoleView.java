package cat.altamirano.view;


import cat.altamirano.model.CentralSoldadura;
import cat.altamirano.model.CintaTransportadora;
import cat.altamirano.tasks.AGVTask;
import cat.altamirano.tasks.RobotTask;

import java.util.List;

public class ConsoleView implements Runnable {

    private final CentralSoldadura centralSoldadura;
    private final CintaTransportadora cintaTransportadora;
    private final List<RobotTask> robotTask;
    private final List<AGVTask> agvTask;

    public ConsoleView(CentralSoldadura centralSoldadura, CintaTransportadora cintaTransportadora,
                       List<RobotTask> robotTask, List<AGVTask> agvTask) {

        this.centralSoldadura = centralSoldadura;
        this.cintaTransportadora = cintaTransportadora;
        this.robotTask = robotTask;
        this.agvTask = agvTask;

    }

    @Override
    public void run() {
        System.out.println("========== CYBERASSEMBLY ==========");
        while (true) {
            mostrarEstado();

            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public void mostrarEstado() {
        System.out.println("Estaciones ocupadas: " +
                centralSoldadura.getEstacionesOcupadas() + " / " +
                centralSoldadura.getNumEstaciones());
        System.out.println("Estado de cinta: " +
                cintaTransportadora.getBateriasActuales() + " / " +
                cintaTransportadora.getCapacidad());
        System.out.println("=====ESTADO DE ROBOTS=========");
        for (RobotTask robot : robotTask) {
            System.out.println("Coches finalizados: " + robot.getCochesFinalizados());
        }
        System.out.println("======ESTADO DE AGV========");
        for (AGVTask agv : agvTask) {
            System.out.println("Baterías producidas: " + agv.getBateriasProducidas());
        }
        System.out.println("Estaciones averiadas: " + centralSoldadura.getEstacionesAveriadas());
        System.out.println("==================================");
    }


}
