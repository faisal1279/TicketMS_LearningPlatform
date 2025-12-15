package model;

public class Train extends Vehicle {
    public Train() {
        super();
    }
    public Train( String trainId,  int capacity,double speed,Route route) {
        super(trainId,capacity,speed, route);
    }
    @Override
    public void start() {
        System.out.println("Start Train");
    }
    @Override
    public void stop() {
        System.out.println("Stop Train");
    }
    @Override
    public double calculateFair(double distance) {
        double fair = distance * 1.5;
        return fair;
    }
}
