package app;

public class Car {

    public void start() {
        startElectricity();
        startCommand();
        startFuelSystem();
        System.out.println("Car has started.");
    }

    private void startElectricity() {
        System.out.println("Electricity is on.");
    }

    private void startCommand() {
        System.out.println("Start command received.");
    }

    private void startFuelSystem() {
        System.out.println("Fuel system is active.");
    }
}