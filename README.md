# Parking Management System

A console-based Java application to manage parking facilities, slots, sensors, and a registry of vehicles with type-specific parking rules.

## Features

- Track parking facility details (name, address)
- Monitor individual slot status (Occupied / Vacant)
- Sensor health monitoring per slot
- Automatic fee calculation based on hourly rate and duration
- Vehicle registry storing owner name and plate number
- Type-specific parking rules (Car, Bike, Truck, etc.)
- Simple text-based system status report
- Console output only — no GUI required

## Tech Stack

- **Language:** Java (JDK 17+)
- **Type:** Console application (no GUI, no web server)
- **Build Tool:** Javac / Maven (either works)
- **Data:** In-memory objects (no database required by default)

## Prerequisites

- JDK 17 or higher
- (Optional) Maven, if you're using it to build

## Installation & Running

1. Clone the repository
   ```bash
   git clone https://github.com/Sobia-khalid770/parking-management-system.git
   cd parking-management-system
   ```

2. Compile the source files
   ```bash
   javac -d out src/**/*.java
   ```

3. Run the application
   ```bash
   java -cp out Main
   ```

   > Replace `Main` with your actual entry-point class name (e.g. `ParkingManagementApp`).

**If using Maven instead:**
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.parking.Main"
```

## Usage

Run the program and it prints the current system status followed by the vehicle registry to the console.

### Sample Output

```
SYSTEM STATUS
Parking Facility: Parking 1
Address: Blue Area, Islamabad
Slot ID: 404
Status: Occupied
Sensor Health: Online
Rate per Hour: PKR 150.0
Integrated Sensor ID: SNS-786
Current Total Fee (2 Hours): PKR 300.0

VEHICLE REGISTRY
Owner Name: Sobia
Plate Number: LEC-5566
Car Rule (BMW): Park within the yellow lines.

Owner Name: Ahmed
Plate Number: KHI-1234
Bike Rule: Use the kickstand on the concrete pad.

Owner Name: Zubair
Plate Number: LHR-9999
Truck Rule: Commercial permit must be displayed on dash.
```

- **System Status** shows the facility, the selected slot's occupancy and sensor state, and the fee calculated from `rate per hour × hours parked`.
- **Vehicle Registry** lists each registered vehicle along with a rule specific to its type (car, bike, truck, etc.), which can be implemented via a `ParkingRule` interface or subclassing (`Car`, `Bike`, `Truck` extending a `Vehicle` base class).


## Core Classes (Suggested Design)

| Class              | Responsibility                                             |
|---------------------|-------------------------------------------------------------|
| `ParkingFacility`   | Holds facility name, address, and its slots                |
| `ParkingSlot`       | Slot ID, occupancy status, rate/hour, fee calculation       |
| `Sensor`            | Sensor ID and health status, linked to a slot               |
| `Vehicle` (abstract)| Base class with owner name and plate number                 |
| `Car`, `Bike`, `Truck` | Subclasses of `Vehicle`, each defining its own parking rule |
| `VehicleRegistry`   | Stores and prints the list of registered vehicles           |
| `Main`              | Entry point — builds sample data and prints the report      |

## Future Enhancements

- Persist data to a database (MySQL) instead of in-memory objects
- Add vehicle entry/exit timestamps for accurate duration tracking
- Build a simple GUI (JavaFX or Swing) as an alternative front-end
- QR code / license plate recognition
- Multi-facility, multi-location support

## License

This project is licensed under the MIT License.

## Contact

For questions or support, reach out at your-email@example.com
