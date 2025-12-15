package model;

/*
 * Entity class to represent Vehicle
 * */
public abstract class Vehicle {
    //    Fields or attributes
    private String id;
    private int capacity;
    private double speed;
    private Route route;

    //    No argument constructor
    public Vehicle(){

    }
    //    all arg constructor
    public Vehicle(String id,int capacity,double speed, Route route ) {
        this.id = id;
        this.capacity = capacity;
        this.speed = speed;
        this.route = route;
    }

    //    Getter Setter
    public String getId() {
        return id;
    }

    public int getCapacity() {
        return capacity;
    }

    public Route getRoute() {
        return route;
    }

    public double getSpeed() {
        return speed;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void printDetails(){
        System.out.println("BusId: " + this.id);
        System.out.println("Capacity: " + this.capacity);
        System.out.println("Speed: " + this.speed);
        System.out.println("Route: " + this.route);

    }
    public abstract void start();
    public abstract void stop();
    public abstract double calculateFair(double distance);

    @Override
    public String toString() {
        return "Vehicle{" +
                "id='" + id + '\'' +
                ", capacity=" + capacity +
                ", speed=" + speed +
                ", route=" + route +
                '}';
    }
}
