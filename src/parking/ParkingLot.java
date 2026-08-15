package parking;

import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.util.Collections;

import parking.discount.DiscountCalculator;
import parking.space.ParkingSpace;
import parking.customer.Customer;
import parking.session.*;
import parking.space.ReservedSpace;
import parking.vehicle.Vehicle;

public class ParkingLot {
    private String lotId;
    private List<ParkingSpace> spaces; // COMPOSITION: Lot owns the spaces
    private List<ReservedSpace> reservedSpaces;
    private Map<String, ParkingSession> activeSessions; // Currently parked vehicles
    private Map<String, Customer> customers; // Customers by ID (AGGREGATION)
    private List<ParkingSession> sessionHistory; // All sessions ever (AGGREGATION)
    private DiscountCalculator discountCalculator;

    public ParkingLot(String lotId, int numSpaces, Map<Integer, String> reservations, DiscountCalculator discountCalculator) {
        if (lotId == null || lotId.isBlank()) {
            throw new IllegalArgumentException("Lot ID cannot be null or empty");
        }
        if (numSpaces <= 0) {
            throw new IllegalArgumentException("Number of spaces must be positive");
        }

        this.lotId = lotId;
        this.spaces = new ArrayList<>();
        this.activeSessions = new HashMap<>();
        this.customers = new HashMap<>();
        this.sessionHistory = new ArrayList<>();
        this.discountCalculator = discountCalculator;

        // Create (compose) all parking spaces owned by this lot
        for (int i = 1; i <= numSpaces; i++) {
            spaces.add(new ParkingSpace(i));
        }

        // Create reserved spaces — caller decides which spaceNumber is for which customerId
        reservedSpaces = new ArrayList<>();
        for (Map.Entry<Integer, String> entry : reservations.entrySet()) {
            reservedSpaces.add(new ReservedSpace(entry.getKey(), entry.getValue()));
        }
    }

    /**
     * Park a vehicle: create a session, occupy a space, and return the ticket.
     */
    private ReservedSpace findReservedSpaceFor(String customerId) {
        return reservedSpaces.stream()
                .filter(s -> s.isAvailable() && s.isReservedFor(customerId))
                .findFirst()
                .orElse(null);
    }

    public Ticket parkVehicle(String customerId, Vehicle vehicle) {
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Customer ID cannot be null or empty");
        }
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }

        // Check if vehicle is already parked
        if (activeSessions.containsKey(vehicle.getPlate())) {
            throw new IllegalStateException("Vehicle " + vehicle.getPlate() + " is already parked");
        }

        // Find available space
        ParkingSpace availableSpace = findReservedSpaceFor(customerId);
        if(availableSpace == null){
            availableSpace = findAvailableSpace();
        }

        if (availableSpace == null) {
            throw new IllegalStateException("No available parking spaces");
        }

        // Get or create customer
        Customer customer = customers.computeIfAbsent(customerId,
                id -> new Customer(id, null));

        // Create and occupy session
        LocalDateTime entryTime = LocalDateTime.now();
        String sessionId = generateSessionId(vehicle.getPlate(), entryTime);

        ParkingSession session = new ParkingSession(sessionId, availableSpace, vehicle, entryTime, customerId);
        availableSpace.occupy(vehicle);
        activeSessions.put(vehicle.getPlate(), session);
        customer.addSessionToHistory(session);

        return session.getTicket();
    }

    /**
     * Unpark a vehicle: end the session, vacate the space, calculate fee, and return it.
     */
    public double unparkVehicle(String vehiclePlate) {
        if (vehiclePlate == null || vehiclePlate.isBlank()) {
            throw new IllegalArgumentException("Vehicle plate cannot be null or empty");
        }

        ParkingSession session = activeSessions.get(vehiclePlate);
        if (session == null) {
            throw new IllegalArgumentException("Vehicle " + vehiclePlate + " is not parked");
        }

        // End the session and calculate fee
        LocalDateTime exitTime = LocalDateTime.now();
        double fee = session.endSession(exitTime);

        String customerId = session.getCustomer();
        Customer customer = customers.get(customerId);
        double finalFee = discountCalculator.calculateDiscountedFee(fee, customer);

        // Vacate the space
        ParkingSpace space = session.getSpace();
        space.vacate();

        // Move session to history and remove from active
        activeSessions.remove(vehiclePlate);
        sessionHistory.add(session);

        return fee;
    }

    public int getAvailableSpaces() {
        return (int) spaces.stream().filter(ParkingSpace::isAvailable).count();
    }

    public int getTotalSpaces() {
        return spaces.size();
    }

    public List<String> getCurrentVehicles() {
        return new ArrayList<>(activeSessions.keySet());
    }

    /**
     * Query a customer's parking history (to support repeat-customer logic later).
     */
    public List<ParkingSession> getCustomerHistory(String customerId) {
        Customer customer = customers.get(customerId);
        if (customer == null) {
            return Collections.emptyList();
        }
        return customer.getParkingHistory();
    }

    private ParkingSpace findAvailableSpace() {
        return spaces.stream()
                .filter(ParkingSpace::isAvailable)
                .findFirst()
                .orElse(null);
    }

    private String generateSessionId(String plate, LocalDateTime time) {
        return "SES-" + plate + "-" + System.nanoTime();
    }

    public String getLotId() {
        return lotId;
    }
}
