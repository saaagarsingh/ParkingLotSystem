package parking.vehicle;

public enum VehicleType {
    CAR(2.0),
    MOTORCYCLE(1.0),
    TRUCK(5.0);

    private final double hourlyRate;

    VehicleType(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }
}
