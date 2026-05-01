public class Main {
    public static void main(String[] args) {
        Customer c = new Customer("Umer","Lahore");
        Vehicle v;

        v = new Car(25, "C101", "Ali", 200);
        c.requestRide(v,210);


        v = new Bike(true, "B101", "Ahmed", 100);
        c.requestRide(v,210);


        v = new Truck(5.5, "T101", "Bilal",300);
        c.requestRide(v, 210);


    }
}

interface Serviceable{
    void service();
}

abstract class Vehicle implements Serviceable{
    String vehicleId;
    String driverName;
    double baseFare;

    Vehicle(String vehicleId, String driverName, double baseFare){
        this.vehicleId = vehicleId;
        this.driverName = driverName;
        this.baseFare = baseFare;
    }
    abstract public double calculateFare(int distance);

    void displayDetails(){
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Driver Name: " + driverName);
        System.out.println("Base Fare: " + baseFare);
    }
}

class Car extends Vehicle{

    int seats;

    Car(int seats, String vehicleId, String driverName, double baseFare) {
        super(vehicleId, driverName, baseFare);
        this.seats = seats;
    }

    @Override
    public double calculateFare(int distance) {
        return (baseFare* distance + 50);
    }

    @Override
    public void service() {
        System.out.println("Car is being serviced.");
    }
}

class Bike extends Vehicle{

    boolean helmetIncluded;

    Bike(boolean helmetIncluded, String vehicleId, String driverName, double baseFare) {
        super(vehicleId, driverName, baseFare);
        this.helmetIncluded = helmetIncluded;
    }

    @Override
    public double calculateFare(int distance) {
        return (baseFare* distance);
    }

    @Override
    public void service() {
        System.out.println("Bike is being serviced.");
    }

}

class Truck extends Vehicle{

    double loadCapacity;

    Truck(double loadCapacity, String vehicleId, String driverName, double baseFare){
        super(vehicleId, driverName, baseFare);
        this.loadCapacity = loadCapacity;
    }

    @Override
    public double calculateFare(int distance) {
        return (baseFare * distance + (loadCapacity*10));
    }

    @Override
    public void service() {
        System.out.println("Truck is being serviced.");

    }
}


class Customer{
    String name;
    String location;

    Customer(String name, String location){
        this.name = name;
        this.location = location;
    }

    void requestRide(Vehicle v, int distance){
        double fare = v.calculateFare(distance);

        System.out.println("\n===== Ride Details =====");
        System.out.println("Customer Name: " + name);
        System.out.println("Location: " + location);
        v.displayDetails();
        System.out.println("Distance: " + distance + " km");
        System.out.println("Total Fare: " + fare);

        v.service();

    }

}

