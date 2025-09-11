package DecoratorPattern;

import FactoryMethodPattern.Shipment;

public class GiftwrapDecorator extends ShipmentDecorator{
    public GiftwrapDecorator(Shipment Shiipment){
        super(Shiipment);
    }
    public String getInfo(){
        return super.getInfo()+ " + Gift Wrapped" ;
    }
    public double getCost(){
        return super.getCost() + 50.0;
    }
}