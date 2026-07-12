package ParkingProject;

class Vehicle {
    private String vehicleNumber;
    private String ownerName;

    public Vehicle(String vehicleNumber, String ownerName) {
        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;
    }
//rules 
    public void parkingRule() {
        System.out.println("Standard Rule: Ensure vehicle is locked.");
    }

    public void displayVehicle() {
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Plate Number: " + vehicleNumber);
    }
}

class Car extends Vehicle {
    private String model;

    public Car(String vehicleNumber, String ownerName, String model) {
        super(vehicleNumber, ownerName);
        this.model = model;
    }

    @Override
    public void parkingRule() {
        System.out.println("Car Rule (" + model + "): Park within the yellow lines.");
    }
}

class Bike extends Vehicle {
    public Bike(String vehicleNumber, String ownerName) {
        super(vehicleNumber, ownerName);
    }

    @Override
    public void parkingRule() {
        System.out.println("Bike Rule: Use the kickstand on the concrete pad.");
    }
}

class Truck extends Vehicle {
    public Truck(String vehicleNumber, String ownerName) {
        super(vehicleNumber, ownerName);
    }

    @Override
    public void parkingRule() {
        System.out.println("Truck Rule: Commercial permit must be displayed on dash.");
    }
}
