package ParkingProject;
class ParkingArea {
    private String parkingName;
    private String location;

    public void setParkingName(String parkingName) { this.parkingName = parkingName; }
    public String getParkingName() { return parkingName; }

    public void setLocation(String location) { this.location = location; }
    public String getLocation() { return location; }

    public void displayArea() {
        System.out.println("Parking Facility: " + parkingName);
        System.out.println("Address: " + location);
    }
}
