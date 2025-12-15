package model;


/*
* Entity class to represent Bus
* */
public class Bus extends Vehicle {

    public Bus( String busId,int capacity,double speed, Route route) {
        super(busId,capacity,speed,route);
    }

    public Bus() {
        super();
    }

    @Override
    public void start() {
        System.out.println("Start Bus..............");
    }

    @Override
    public void stop() {
        System.out.println("Stop Bus...........");
    }
    @Override
    public double calculateFair(double distance) {
        double fair = distance * 2.5;
        return fair;
    }
}
