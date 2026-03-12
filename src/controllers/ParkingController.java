package controllers;

import models.Vehicle;
import models.Ticket;
import services.ParkingService;
import java.util.List;
import models.ParkingSlot;

public class ParkingController {
    private ParkingService parkingService;

    public ParkingController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        return parkingService.parkVehicle(vehicle);
    }

    public Ticket exitVehicle(String plateNumber) {
        return parkingService.exitVehicle(plateNumber);
    }

    public Ticket searchVehicle(String plateNumber) {
        return parkingService.searchVehicle(plateNumber);
    }

    public List<ParkingSlot> getAvailableSlots() {
        return parkingService.getParkingLot().showAvailableSlots();
    }
    
    public List<ParkingSlot> getAllSlots() {
        return parkingService.getParkingLot().getSlots();
    }
}
