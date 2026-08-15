package parking.discount;

import parking.customer.Customer;

public class NoDiscountCalculator implements DiscountCalculator{
    public double calculateDiscountedFee(double originalFee, Customer customer){
        return originalFee;
    }
}
