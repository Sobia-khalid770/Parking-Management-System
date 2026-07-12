package ParkingProject;
class ParkingSlot extends ParkingArea {
    private int slotNumber;
    private boolean isAvailable;

    public void setSlotNumber(int slotNumber) { this.slotNumber = slotNumber; }
    public int getSlotNumber() { return slotNumber; }

    public void setAvailable(boolean available) {  isAvailable = available; }
    public boolean isAvailable() { return isAvailable; }

    public void displaySlot() {
        displayArea();
        System.out.println("Slot ID: " + slotNumber);
        System.out.println("Status: " + (isAvailable ? "Vacant" : "Occupied"));
    }
}
