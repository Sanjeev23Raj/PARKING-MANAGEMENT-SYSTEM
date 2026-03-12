package models;

public class ParkingSlot {
    private int slotId;
    private SlotType slotType;
    private boolean isOccupied;
    private Vehicle parkedVehicle;

    public ParkingSlot(int slotId, SlotType slotType) {
        this.slotId = slotId;
        this.slotType = slotType;
        this.isOccupied = false;
        this.parkedVehicle = null;
    }

    public int getSlotId() { return slotId; }
    public SlotType getSlotType() { return slotType; }
    public boolean isOccupied() { return isOccupied; }
    public Vehicle getParkedVehicle() { return parkedVehicle; }

    public void parkVehicle(Vehicle vehicle) {
        this.isOccupied = true;
        this.parkedVehicle = vehicle;
    }

    public void removeVehicle() {
        this.isOccupied = false;
        this.parkedVehicle = null;
    }
}
