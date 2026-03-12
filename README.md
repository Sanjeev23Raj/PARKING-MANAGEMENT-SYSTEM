# Smart Park - Parking Lot Management System

## Overview
**Smart Park** is a sophisticated yet easy-to-use prototype for a Parking Lot Management System. Built with Java and a custom-styled, modern Java Swing UI, it handles core operations such as vehicle entry, secure slot allocation, exit processing (with dynamic fee calculation), and real-time space monitoring.

## 🌟 Key Features
*   **Intelligent Allocation**: Automatically assigns the correct parking slot size based on vehicle type (Bike, Car, Truck).
*   **Dynamic Fee Calculation**: Computes parking fees per hour based on the duration of the stay (`Bike: ₹10/hr`, `Car: ₹20/hr`, `Truck: ₹40/hr`).
*   **Live Dashboard**: Monitor 30 predefined parking spots (10 Small, 10 Medium, 10 Large) indicating whether they are "Occupied" or "Available".
*   **Search Capability**: Look up parked vehicles actively in the system by their plate number.
*   **Modern UI**: Designed with a sleek, responsive card-based layout featuring a sidebar navigation system.

## 🛠 Tech Stack
*   **Language**: Java (JDK 8 or higher)
*   **UI Framework**: Java Swing (javax.swing.*)
*   **Architecture Pattern**: Model-View-Controller (MVC)
*   **Storage**: In-Memory Data Structures (Collections framework)

## 📂 Project Structure (MVC)
```text
management system/
├── src/
│   ├── Main.java                        # System Entry Point
│   ├── models/                          # Data & Entity Classes
│   │   ├── Vehicle.java                 # Base abstract class
│   │   ├── Bike.java, Car.java, Truck.java
│   │   ├── ParkingSlot.java, ParkingLot.java
│   │   ├── Ticket.java
│   │   ├── VehicleType.java, SlotType.java (Enums)
│   ├── services/                        # Business Logic
│   │   └── ParkingService.java          # Handles allocation, exits, calculations
│   ├── controllers/                     # Mediation Layer
│   │   └── ParkingController.java       # Connects Views to Services
│   └── views/                           # Frontend Layer
│       └── MainDashboard.java           # Java Swing UI Panels
└── bin/                                 # Compiled .class files
```

## 🚀 Setup & Execution 

1. **Verify Prerequisites**: Ensure you have `javac` and `java` commands available in your terminal/command prompt.
2. **Compile the App**: Open your terminal in the root directory (`management system`) and run:
   ```bash
   mkdir bin
   javac -d bin src/models/*.java src/services/*.java src/controllers/*.java src/views/*.java src/Main.java
   ```
3. **Run the App**: Execute the main class:
   ```bash
   java -cp bin Main
   ```