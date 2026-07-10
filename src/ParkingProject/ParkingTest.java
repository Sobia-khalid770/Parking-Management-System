package ParkingProject;

public class ParkingTest {
    public static void main(String[] args) {
        SmartSlot slot = new SmartSlot();
        slot.setParkingName("Parking 1 ");
        slot.setLocation("Blue Area, Islamabad");
        slot.setSlotNumber(404);
        slot.setAvailable(false);
        slot.setSensorStatus("Online");
        slot.setHourlyRate(150.0);

        SmartSlot.Sensor hardware = slot.new Sensor();
        hardware.setSensorID("SNS-786");

        Car myCar = new Car("LEC-5566", "Sobia", "BMW");
        Bike myBike = new Bike("KHI-1234", "Ahmed");
        Truck myTruck = new Truck("LHR-9999", "Zubair");

        System.out.println(" SYSTEM STATUS ");
        slot.displaySmartSlot();
        hardware.displaySensorDetails();
        System.out.println("Current Total Fee (2 Hours): PKR " + slot.calculateFee(2));

        System.out.println("\n VEHICLE REGISTRY ");
        myCar.displayVehicle();
        myCar.parkingRule();
        
        System.out.println();
        myBike.displayVehicle();
        myBike.parkingRule();
        
        System.out.println();
        myTruck.displayVehicle();
        myTruck.parkingRule();
    }
}
