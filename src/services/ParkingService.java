package services;

import models.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ParkingService {
    private ParkingLot parkingLot;
    private Map<String, Ticket> activeTickets;

    public ParkingService(int small, int medium, int large) {
        this.parkingLot = new ParkingLot(small, medium, large);
        this.activeTickets = new HashMap<>();
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        ParkingSlot slot = parkingLot.allocateSlot(vehicle.getVehicleType());
        if (slot != null) {
            slot.parkVehicle(vehicle);
            String ticketId = UUID.randomUUID().toString().substring(0, 8);
            Ticket ticket = new Ticket(ticketId, vehicle, slot);
            activeTickets.put(vehicle.getPlateNumber(), ticket);
            return ticket;
        }
        return null; // Parking full for this type
    }

    public Ticket exitVehicle(String plateNumber) {
        Ticket ticket = activeTickets.get(plateNumber);
        if (ticket != null) {
            ticket.setExitTime(LocalDateTime.now());
            double fee = calculateFee(ticket);
            ticket.setParkingFee(fee);
            parkingLot.freeSlot(ticket.getSlot());
            activeTickets.remove(plateNumber);
            return ticket;
        }
        return null; // Vehicle not found
    }

    public Ticket searchVehicle(String plateNumber) {
        return activeTickets.get(plateNumber);
    }

    public ParkingLot getParkingLot() {
        return parkingLot;
    }

    private double calculateFee(Ticket ticket) {
        Duration duration = Duration.between(ticket.getEntryTime(), ticket.getExitTime());
        long hours = duration.toHours();
        if (duration.toMinutes() % 60 > 0) {
            hours++; // round up to next hour
        }
        // Minimum 1 hour fee if parked for less than an hour
        if(hours == 0) {
            hours = 1;
        }

        double ratePerHour = 0;
        switch (ticket.getVehicle().getVehicleType()) {
            case BIKE: ratePerHour = 10; break;
            case CAR: ratePerHour = 20; break;
            case TRUCK: ratePerHour = 40; break;
        }

        return ratePerHour * hours;
    }
}
