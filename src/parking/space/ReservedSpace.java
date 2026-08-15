package parking.space;

public class ReservedSpace extends ParkingSpace {
    private final String reservedForCustomerId;

    public ReservedSpace(int spaceNumber, String customerId){
        super(spaceNumber);
        this.reservedForCustomerId = customerId;
    }

    public boolean isReservedFor(String customerId) {
        return reservedForCustomerId.equals(customerId);
    }

    public String getReservedForCustomerId() {
        return reservedForCustomerId;
    }

}
