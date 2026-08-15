package parking.session;

import parking.vehicle.Vehicle;

public class Ticket {
    private String ticketId; // Unique identifier
    private int spaceNumber;
    private Vehicle vehicle; // The vehicle on the ticket
    private java.time.LocalDateTime entryTime;

    /**
     * A Ticket is composed (owned) by a ParkingSession.
     * It should only be created by the session and destroyed when the session ends.
     */
    public Ticket(String ticketId, int spaceNumber, Vehicle vehicle, java.time.LocalDateTime entryTime) {
        if (ticketId == null || ticketId.isBlank()) {
            throw new IllegalArgumentException("Ticket ID cannot be null or empty");
        }
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }
        if (entryTime == null) {
            throw new IllegalArgumentException("Entry time cannot be null");
        }
        this.ticketId = ticketId;
        this.spaceNumber = spaceNumber;
        this.vehicle = vehicle;
        this.entryTime = entryTime;
    }

    public String getTicketId() {
        return ticketId;
    }

    public int getSpaceNumber() {
        return spaceNumber;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public java.time.LocalDateTime getEntryTime() {
        return entryTime;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticketId='" + ticketId + '\'' +
                ", spaceNumber=" + spaceNumber +
                ", vehicle=" + vehicle +
                ", entryTime=" + entryTime +
                '}';
    }
}
