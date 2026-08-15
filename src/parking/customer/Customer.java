package parking.customer;

import java.util.List;
import parking.session.ParkingSession;
import java.util.ArrayList;

public class Customer {
    private String customerId;
    private String phoneNumber;
    private List<ParkingSession> parkingHistory; // AGGREGATION

    public Customer(String customerId, String phoneNumber) {
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Customer ID cannot be null or empty");
        }
        this.customerId = customerId;
        this.phoneNumber = phoneNumber;
        this.parkingHistory = new ArrayList<>();
    }

    /**
     * Add a session to the customer's history.
     * This is aggregation: the Customer keeps a record, but doesn't own the session lifecycle.
     */
    public void addSessionToHistory(ParkingSession session) {
        if (session == null) {
            throw new IllegalArgumentException("Session cannot be null");
        }
        parkingHistory.add(session);
    }

    /**
     * Calculate the customer's total parking count.
     * Used to determine if they qualify for repeat-customer discounts.
     */
    public int getTotalParkingSessions() {
        return parkingHistory.size();
    }

    public java.util.List<ParkingSession> getParkingHistory() {
        return new java.util.ArrayList<>(parkingHistory); // Defensive copy
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerId='" + customerId + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", totalSessions=" + parkingHistory.size() +
                '}';
    }
}
