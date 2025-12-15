package model;

public class Taxi extends Vehicle {


    public Taxi() {
        super();
    }

    public Taxi(String busId,int capacity,double speed,  Route route) {
        super(busId, capacity,speed,route);
    }

    @Override
    public void start() {
        System.out.println("Start Taxi");
    }

    @Override
    public void stop() {
        System.out.println("Stop Taxi");
    }
    @Override
    public double calculateFair(double distance) {
        return 50 + (distance * 10);
    }
}
