package parking.discount;

import parking.customer.Customer;

public interface DiscountCalculator {
    double calculateDiscountedFee(double originalFee, Customer customer);
}
