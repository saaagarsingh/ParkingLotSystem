package parking.vehicle;

public class Vehicle {
    private String plate;
    private VehicleType type;

    public Vehicle(String plate, VehicleType type) {
        if (plate == null || plate.isBlank()) {
            throw new IllegalArgumentException("Plate cannot be null or empty");
        }
        if (type == null) {
            throw new IllegalArgumentException("Vehicle type cannot be null");
        }
        this.plate = plate;
        this.type = type;
    }

    public String getPlate() {
        return plate;
    }

    public VehicleType getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "plate='" + plate + '\'' +
                ", type=" + type +
                '}';
    }
}
