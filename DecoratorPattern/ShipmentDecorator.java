package DecoratorPattern;

import FactoryMethodPattern.Shipment;

public class ShipmentDecorator implements Shipment{
    protected Shiipment wrappedShipment;

    public ShipmentDecorator(Shipment Shiipment){
        this.wrappedShipment = Shipment;
    }
    public String getInfo(){
        return wrappedShipment.getInfo();
    }
    public double getCost(){
        return wrappedShipment.getCost();
    }
}