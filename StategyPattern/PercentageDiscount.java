

public class PercentageDiscount implements DiscountStrategy{
    private double percentage;

    public PercentageDiscount(double percentage){
        this.percentage = percentage;
    }
    public double applyDiscount(order order){
        return order.getTotalPrice()*(1.0 - percentage/100.0);
    }
}