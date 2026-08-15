package parking.session;

import parking.vehicle.Vehicle;
import parking.space.ParkingSpace;

public class ParkingSession {
        private String sessionId;
        private Ticket ticket; // COMPOSITION: ParkingSession owns the Ticket
        private ParkingSpace space; // ASSOCIATION: aware of the space but doesn't own it
        private Vehicle vehicle; // ASSOCIATION: reference to the vehicle
        private java.time.LocalDateTime exitTime;
        private double fee;
        private String customerId;

        public ParkingSession(String sessionId, ParkingSpace space, Vehicle vehicle,
                              java.time.LocalDateTime entryTime, String customerId) {
            if (sessionId == null || sessionId.isBlank()) {
                throw new IllegalArgumentException("Session ID cannot be null or empty");
            }
            if (space == null || vehicle == null || entryTime == null) {
                throw new IllegalArgumentException("Space, vehicle, and entry time cannot be null");
            }

            this.sessionId = sessionId;
            this.space = space;
            this.vehicle = vehicle;
            this.exitTime = null;
            this.fee = 0.0;

            // Create and own the Ticket (COMPOSITION)
            String ticketId = generateTicketId(sessionId);
            this.ticket = new Ticket(ticketId, space.getSpaceNumber(), vehicle, entryTime);
            this.customerId = customerId;
        }

        /**
         * End the parking session, calculate fee, and return the fee amount.
         */
        public double endSession(java.time.LocalDateTime exitTime) {
            if (exitTime == null) {
                throw new IllegalArgumentException("Exit time cannot be null");
            }
            if (exitTime.isBefore(ticket.getEntryTime())) {
                throw new IllegalArgumentException("Exit time cannot be before entry time");
            }

            this.exitTime = exitTime;

            // Calculate duration in hours
            double durationHours = java.time.temporal.ChronoUnit.MINUTES
                    .between(ticket.getEntryTime(), exitTime) / 60.0;
            durationHours = Math.max(durationHours, 0.1); // Minimum 6 minutes

            // Apply fee calculation
            this.fee = durationHours * vehicle.getType().getHourlyRate();

            return fee;
        }

        public boolean isActive() {
            return exitTime == null;
        }

        public String getSessionId() {
            return sessionId;
        }

        public Ticket getTicket() {
            return ticket;
        }

        public Vehicle getVehicle() {
            return vehicle;
        }

        public ParkingSpace getSpace() {
            return space;
        }

        public java.time.LocalDateTime getExitTime() {
            return exitTime;
        }

        public double getFee() {
            return fee;
        }

        public String getCustomer(){
            return customerId;
        }

        private String generateTicketId(String sessionId) {
            return "TKT-" + sessionId;
        }

        @Override
        public String toString() {
            return "ParkingSession{" +
                    "sessionId='" + sessionId + '\'' +
                    ", ticket=" + ticket +
                    ", vehicle=" + vehicle +
                    ", exitTime=" + exitTime +
                    ", fee=" + fee +
                    '}';
        }
}
