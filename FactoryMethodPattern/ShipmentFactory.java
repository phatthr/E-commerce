package FactoryMethodPattern;

public class ShipmentFactiry {
    public Shipment CreateShipment(String type){
        if("STANDARD".equalsIgnoreCase(type)){
            return new StandardShipment();
        }else if("EXPRESS".equalsIgnoreCase(type)){
            return new ExpressShipment();
        }
        throw new IllegalArgumentExeption("Unknow Shipment.");
    }
    
}