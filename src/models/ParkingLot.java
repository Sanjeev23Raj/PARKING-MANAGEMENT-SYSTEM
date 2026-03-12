package models;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private List<ParkingSlot> slots;

    public ParkingLot(int smallSlots, int mediumSlots, int largeSlots) {
        slots = new ArrayList<>();
        int idCounter = 1;
        for (int i = 0; i < smallSlots; i++) {
            slots.add(new ParkingSlot(idCounter++, SlotType.SMALL));
        }
        for (int i = 0; i < mediumSlots; i++) {
            slots.add(new ParkingSlot(idCounter++, SlotType.MEDIUM));
        }
        for (int i = 0; i < largeSlots; i++) {
            slots.add(new ParkingSlot(idCounter++, SlotType.LARGE));
        }
    }

    public List<ParkingSlot> getSlots() {
        return slots;
    }

    public ParkingSlot allocateSlot(VehicleType vehicleType) {
        SlotType requiredType = getRequiredSlotType(vehicleType);
        for (ParkingSlot slot : slots) {
            if (!slot.isOccupied() && slot.getSlotType() == requiredType) {
                return slot;
            }
        }
        return null;
    }

    public void freeSlot(ParkingSlot slot) {
        slot.removeVehicle();
    }

    public List<ParkingSlot> showAvailableSlots() {
        List<ParkingSlot> availableSlots = new ArrayList<>();
        for (ParkingSlot slot : slots) {
            if (!slot.isOccupied()) {
                availableSlots.add(slot);
            }
        }
        return availableSlots;
    }

    private SlotType getRequiredSlotType(VehicleType vehicleType) {
        switch (vehicleType) {
            case BIKE: return SlotType.SMALL;
            case CAR: return SlotType.MEDIUM;
            case TRUCK: return SlotType.LARGE;
            default: return SlotType.SMALL;
        }
    }
}
