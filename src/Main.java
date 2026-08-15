import parking.ParkingLot;
import parking.discount.NoDiscountCalculator;
import parking.discount.RepeatCustomerDiscountedFee;
import parking.session.Ticket;
import parking.vehicle.Vehicle;
import parking.vehicle.VehicleType;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // --- Setup ---
        // Reserved spaces: space number 6 → customer "ALICE", space number 7 → customer "BOB"
        Map<Integer, String> reservations = new HashMap<>();
        reservations.put(6, "ALICE");
        reservations.put(7, "BOB");

        // Lot with 5 regular spaces + 2 reserved, using repeat-customer discounts
        ParkingLot lot = new ParkingLot("LOT-1", 5, reservations, new RepeatCustomerDiscountedFee());

        System.out.println("=== Parking Lot Demo ===");
        System.out.println("Regular spaces: 5, Reserved spaces: 2");
        System.out.println("Discount policy: 10% at 5 sessions, 20% at 10 sessions\n");

        // --- Test 1: Reserved space works ---
        System.out.println("--- Test 1: Reserved space ---");
        Vehicle aliceCar = new Vehicle("ALICE-001", VehicleType.CAR);
        Ticket t1 = lot.parkVehicle("ALICE", aliceCar);
        System.out.println("ALICE parked in space: " + t1.getSpaceNumber()
                + " (expected: 6, her reserved space)");
        double fee1 = lot.unparkVehicle("ALICE-001");
        System.out.printf("ALICE fee (1st session, no discount): $%.2f%n%n", fee1);

        // --- Test 2: Non-reserved customer cannot use reserved space ---
        System.out.println("--- Test 2: Non-reserved customer uses regular space ---");
        Vehicle strangeCar = new Vehicle("STRANGER-001", VehicleType.CAR);
        Ticket t2 = lot.parkVehicle("STRANGER", strangeCar);
        System.out.println("STRANGER parked in space: " + t2.getSpaceNumber()
                + " (expected: 1-5, a regular space)");
        lot.unparkVehicle("STRANGER-001");
        System.out.println();

        // --- Test 3: Build up session count to trigger discount ---
        System.out.println("--- Test 3: ALICE parks 5 more times to hit discount threshold ---");
        for (int i = 2; i <= 5; i++) {
            Vehicle v = new Vehicle("ALICE-00" + i, VehicleType.CAR);
            lot.parkVehicle("ALICE", v);
            lot.unparkVehicle("ALICE-00" + i);
        }
        System.out.println("ALICE now has 5 sessions. Parking one more time...");

        // 6th session — should get 10% discount
        Vehicle alice6 = new Vehicle("ALICE-006", VehicleType.CAR);
        lot.parkVehicle("ALICE", alice6);
        double fee6 = lot.unparkVehicle("ALICE-006");
        System.out.printf("ALICE fee (6th session, 10%% discount applied): $%.2f%n%n", fee6);

        // --- Test 4: No-discount lot comparison ---
        System.out.println("--- Test 4: Same scenario, different lot with no discounts ---");
        ParkingLot flatLot = new ParkingLot("LOT-2", 5, new HashMap<>(), new NoDiscountCalculator());
        for (int i = 1; i <= 6; i++) {
            Vehicle v = new Vehicle("BOB-00" + i, VehicleType.CAR);
            flatLot.parkVehicle("BOB", v);
            flatLot.unparkVehicle("BOB-00" + i);
        }
        Vehicle bob7 = new Vehicle("BOB-007", VehicleType.CAR);
        flatLot.parkVehicle("BOB", bob7);
        double bobFee = flatLot.unparkVehicle("BOB-007");
        System.out.printf("BOB fee (7th session, flat lot — no discount): $%.2f%n", bobFee);

        System.out.println("\n=== Demo complete ===");
    }
}