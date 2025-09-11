package DecoratorPattern;
import DataModels.order;
import FactoryMethodPattern.*;

public class InsuranceDecorator<Order> extends ShipmentDecorator {
    private final Order order;
    public InsuranceDecorator(Shipment wrappedShipment, order order){
        super(wrappedShipment);
        this.order = order;
    }
    public String getInfo(){
        return super.getInfo() + " + Insurance";
    }
    public double getCost(){
        return super.getCost() + order.getTotalPrice() + 10/100.0;
    }
}