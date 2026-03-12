package models;

import java.time.LocalDateTime;

public abstract class Vehicle {
    protected String plateNumber;
    protected VehicleType vehicleType;
    protected LocalDateTime entryTime;

    public Vehicle(String plateNumber, VehicleType vehicleType) {
        this.plateNumber = plateNumber;
        this.vehicleType = vehicleType;
        this.entryTime = LocalDateTime.now();
    }

    public String getPlateNumber() { return plateNumber; }
    public VehicleType getVehicleType() { return vehicleType; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public void setEntryTime(LocalDateTime entryTime) { this.entryTime = entryTime; }
}
