import model.*;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        instances of routes
        Route route1 = new Route("Route-1","Farmgate","Motijheel",20);
        Route route2 = new Route("Route-2","Dhaka","Rajshahi",10);

//        Instances of vehicles
        Vehicle bus = new Bus("Bus-1",40,100,route1);
        Vehicle taxi = new Taxi("Taxi-1",4,50,route1);
        Vehicle train = new Train("Train-1",400,150,route1);

        Ticket ticket1 = new Ticket("Ticket-1","Mr. xyz",bus);
        Ticket ticket2 = new Ticket("Ticket-2","Mr. abc",taxi);
        Ticket ticket3 = new Ticket("Ticket-3","Mr. pgr",train);

        List<Vehicle> vehicles = new ArrayList<Vehicle>();
        vehicles.add(bus);
        vehicles.add(taxi);
        vehicles.add(train);

        for(Vehicle vehicle : vehicles){
            vehicle.start();
            vehicle.stop();
        }
        ticket1.printTicket();
        ticket2.printTicket();
        ticket3.printTicket();
    }
}