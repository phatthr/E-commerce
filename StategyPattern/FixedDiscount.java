

public class FixedDiscount implements DiscountStrategy{
    private final double amount;

    public FixedDiscount(double amount){
        this.amount = amount;
    }
    public double applyDiscount(order order){
        return Math.max(0,order.getTotalPrice() - amount);
    }
}