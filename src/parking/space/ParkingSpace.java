package parking.space;

import parking.vehicle.Vehicle;

public class ParkingSpace {
    private int spaceNumber;
    private SpaceStatus status;
    private Vehicle currentOccupant; // ASSOCIATION: reference to an independent Vehicle

    public ParkingSpace(int spaceNumber) {
        if (spaceNumber <= 0) {
            throw new IllegalArgumentException("Space number must be positive");
        }
        this.spaceNumber = spaceNumber;
        this.status = SpaceStatus.AVAILABLE;
        this.currentOccupant = null;
    }

    /**
     * Occupy this space with a vehicle.
     * This is an association: the space doesn't own the vehicle.
     */
    public void occupy(Vehicle vehicle) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }
        if (status != SpaceStatus.AVAILABLE) {
            throw new IllegalStateException("Space " + spaceNumber + " is not available");
        }
        this.currentOccupant = vehicle;
        this.status = SpaceStatus.OCCUPIED;
    }

    /**
     * Vacate this space, returning the vehicle that was parked here.
     */
    public Vehicle vacate() {
        if (status != SpaceStatus.OCCUPIED) {
            throw new IllegalStateException("Space " + spaceNumber + " is not occupied");
        }
        Vehicle leaving = currentOccupant;
        this.currentOccupant = null;
        this.status = SpaceStatus.AVAILABLE;
        return leaving;
    }

    public boolean isAvailable() {
        return status == SpaceStatus.AVAILABLE;
    }

    public int getSpaceNumber() {
        return spaceNumber;
    }

    public SpaceStatus getStatus() {
        return status;
    }

    public Vehicle getCurrentOccupant() {
        return currentOccupant;
    }
}
