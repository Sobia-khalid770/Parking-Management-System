package ParkingProject;
class SmartSlot extends ParkingSlot {
    private String sensorStatus;
    private double hourlyRate;

    public void setSensorStatus(String sensorStatus) { this.sensorStatus = sensorStatus; }
    public String getSensorStatus() { return sensorStatus; }

    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }
    public double getHourlyRate() { return hourlyRate; }

    public double calculateFee(int hours) {
        return hours * hourlyRate;
    }

    public double calculateFee(int hours, int rate) {
        return hours * rate;
    }

    public void displaySmartSlot() {
        displaySlot();
        System.out.println("Sensor Health: " + sensorStatus);
        System.out.println("Rate per Hour: PKR " + hourlyRate);
    }

    class Sensor {
        private String sensorID;

        public void setSensorID(String sensorID) { this.sensorID = sensorID; }
        public String getSensorID() { return sensorID; }

        public void displaySensorDetails() {
            System.out.println("Integrated Sensor ID: " + sensorID);
        }
    }
}