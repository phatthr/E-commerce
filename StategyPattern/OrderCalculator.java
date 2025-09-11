

public class OrderCalculator {
    public double calculateFinalPrice(order order, DiscountStrategy strategy){
        return strategy.applyDiscount(order);
    }
}