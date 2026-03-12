# Class Diagram - Smart Park Management System

The following diagram illustrates the Object-Oriented Architecture for the Parking Lot Management System using Mermaid syntax.

```mermaid
classDiagram
    %% Core Abstract Vehicle Class
    class Vehicle {
        <<abstract>>
        #String plateNumber
        #VehicleType vehicleType
        #LocalDateTime entryTime
        +getPlateNumber() String
        +getVehicleType() VehicleType
        +getEntryTime() LocalDateTime
        +setEntryTime(LocalDateTime)
    }

    %% Concrete Vehicle Types
    class Bike {
        +Bike(String plateNumber)
    }

    class Car {
        +Car(String plateNumber)
    }

    class Truck {
        +Truck(String plateNumber)
    }

    Vehicle <|-- Bike
    Vehicle <|-- Car
    Vehicle <|-- Truck

    %% Parking Spot Components
    class ParkingSlot {
        -int slotId
        -SlotType slotType
        -boolean isOccupied
        -Vehicle parkedVehicle
        +getSlotId() int
        +getSlotType() SlotType
        +isOccupied() boolean
        +getParkedVehicle() Vehicle
        +parkVehicle(Vehicle)
        +removeVehicle()
    }

    class ParkingLot {
        -List~ParkingSlot~ slots
        +ParkingLot(int small, int medium, int large)
        +getSlots() List~ParkingSlot~
        +allocateSlot(VehicleType) ParkingSlot
        +freeSlot(ParkingSlot)
        +showAvailableSlots() List~ParkingSlot~
        -getRequiredSlotType(VehicleType) SlotType
    }

    ParkingLot "1" *-- "*" ParkingSlot : contains

    %% Ticket Component
    class Ticket {
        -String ticketId
        -Vehicle vehicle
        -LocalDateTime entryTime
        -LocalDateTime exitTime
        -double parkingFee
        -ParkingSlot slot
        +getTicketId() String
        +getVehicle() Vehicle
        +getSlot() ParkingSlot
        +getEntryTime() LocalDateTime
        +getExitTime() LocalDateTime
        +setExitTime(LocalDateTime)
        +getParkingFee() double
        +setParkingFee(double)
    }

    Ticket --> Vehicle
    Ticket --> ParkingSlot

    %% Services (Business Logic)
    class ParkingService {
        -ParkingLot parkingLot
        -Map~String, Ticket~ activeTickets
        +ParkingService(int small, int medium, int large)
        +parkVehicle(Vehicle) Ticket
        +exitVehicle(String plateNumber) Ticket
        +searchVehicle(String plateNumber) Ticket
        +getParkingLot() ParkingLot
        -calculateFee(Ticket) double
    }

    ParkingService --> ParkingLot
    ParkingService --> Ticket

    %% Controllers (Mediation)
    class ParkingController {
        -ParkingService parkingService
        +ParkingController(ParkingService)
        +parkVehicle(Vehicle) Ticket
        +exitVehicle(String plateNumber) Ticket
        +searchVehicle(String plateNumber) Ticket
        +getAvailableSlots() List~ParkingSlot~
        +getAllSlots() List~ParkingSlot~
    }

    ParkingController --> ParkingService

    %% Views (UI)
    class MainDashboard {
        -ParkingController controller
        +MainDashboard(ParkingController)
        -createParkPanel() JPanel
        -createExitPanel() JPanel
        -createSlotsPanel() JPanel
        -createSearchPanel() JPanel
        -showMsg()
        -showHtmlMsg()
    }

    MainDashboard --> ParkingController

    %% Enums
    class VehicleType {
        <<enumeration>>
        CAR
        BIKE
        TRUCK
    }
    class SlotType {
        <<enumeration>>
        SMALL
        MEDIUM
        LARGE
    }
```
