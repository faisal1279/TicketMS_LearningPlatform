package model;

public class Ticket {
    private String ticketId;
    private String passengerName;
    private double fair;
    private  Vehicle vehicle;

    public Ticket(){
    }
    public Ticket(String ticketId, String passengerName, Vehicle vehicle) {
        this.ticketId = ticketId;
        this.passengerName = passengerName;
        this.vehicle = vehicle;
        this.fair = vehicle.calculateFair(vehicle.getRoute().getDistance());
    }
    public String getPassengerName() {
        return passengerName;
    }
    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }
    public String getTicketId() {
        return ticketId;
    }
    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }
    public double getFair() {
        return fair;
    }
    public void setFair(double fair) {
        this.fair = fair;
    }
    public Vehicle getVehicle() {
        return vehicle;
    }
    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
    public void printTicket(){
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Passenger Name: " + passengerName);
        System.out.println("Fair: " + fair);
        System.out.println("Vehicle: " + vehicle);
    }
}
