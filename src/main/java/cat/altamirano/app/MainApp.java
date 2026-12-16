package cat.altamirano.app;

import cat.altamirano.model.CentralSoldadura;
import cat.altamirano.model.CintaTransportadora;
import cat.altamirano.model.SupervisorCentral;
import cat.altamirano.model.TablaRegistradora;
import cat.altamirano.tasks.AGVTask;
import cat.altamirano.tasks.RobotTask;
import cat.altamirano.tasks.SensorAvariesTask;
import cat.altamirano.tasks.TecnicManteniment;
import cat.altamirano.view.ConsoleView;

import java.util.ArrayList;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {

        //Creamos los recursos

        CentralSoldadura centralSoldadura = new CentralSoldadura(3);
        CintaTransportadora cintaTransportadora = new CintaTransportadora(10);
        TablaRegistradora tablaRegistradora = new TablaRegistradora();
        SupervisorCentral supervisor = new SupervisorCentral();
        SensorAvariesTask hiloSensor = new SensorAvariesTask(centralSoldadura);
        TecnicManteniment hiloTecnico = new TecnicManteniment(centralSoldadura);

        //Creamos los ArrayList de Robot y AGV
        List<RobotTask> robots = new ArrayList<>();
        List<AGVTask> agvs = new ArrayList<>();

        //Añadir 2 robots
        robots.add(new RobotTask(1, cintaTransportadora,
                centralSoldadura, tablaRegistradora, supervisor));

        robots.add(new RobotTask(2, cintaTransportadora,
                centralSoldadura, tablaRegistradora, supervisor));

        //Añadir 2 AGVs
        agvs.add(new AGVTask(1, cintaTransportadora));
        agvs.add(new AGVTask(2, cintaTransportadora));

        //Creamos los hilos
        Thread hiloRobot1 = new Thread(robots.get(0));
        Thread hiloRobot2 = new Thread(robots.get(1));
        Thread hiloAgv1 = new Thread(agvs.get(0));
        Thread hiloAgv2 = new Thread(agvs.get(1));

        //Creamos e iniciamos hilo View
        ConsoleView consoleView = new ConsoleView(
                centralSoldadura,
                cintaTransportadora,
                robots,
                agvs
        );

        Thread hiloDashboard = new Thread(consoleView);
        hiloDashboard.start();

        //Iniciamos los hilos
        hiloRobot1.start();
        hiloRobot2.start();
        hiloAgv1.start();
        hiloAgv2.start();
        hiloSensor.start();
        hiloTecnico.start();

        // Dejamos trabajar la fábrica durante 5 segundos.
        try {
            Thread.sleep(5000);

            // Activamos la alerta de emergencia.
            supervisor.activarAlerta();

            // Esperamos 5 segundos con la alerta activa.
            Thread.sleep(5000);

            // Resolvemos la alerta.
            supervisor.solucionarAlerta();

            // Dejamos trabajar de nuevo la fábrica durante 5 segundos.
            Thread.sleep(5000);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Detenemos los hilos
        hiloRobot1.interrupt();
        hiloRobot2.interrupt();
        hiloAgv1.interrupt();
        hiloAgv2.interrupt();
        hiloDashboard.interrupt();
        hiloSensor.interrupt();
        hiloTecnico.interrupt();

        // Esperamos a que todos los hilos terminen
        try {
            hiloRobot1.join();
            hiloRobot2.join();
            hiloAgv1.join();
            hiloAgv2.join();
            hiloDashboard.join();
            hiloSensor.join();
            hiloTecnico.join();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("!!!Simulación finalizada.!!!!!!!!");

    }
}