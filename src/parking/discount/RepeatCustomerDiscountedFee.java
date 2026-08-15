package parking.discount;

import parking.customer.Customer;

public class RepeatCustomerDiscountedFee implements DiscountCalculator{
    public double calculateDiscountedFee(double originalFee, Customer customer){
        int parkingSessions = customer.getTotalParkingSessions();

        if(parkingSessions >= 5 && parkingSessions < 10){
            return originalFee - (originalFee * 0.05);
        }

        return originalFee - (originalFee * 0.1);
    }
}
