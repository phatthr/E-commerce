import datamodels.*;
import java.util.List;
import DecoratorPattern.*;
import FactoryMethodPattern.*;
import ObserverPattern.*;
import StategyPattern.*;
public class TestRunner {
    public static void main(String[] args) {
        System.out.println("---- E-commerce System Simulation ----");

        // Setup
        Product laptop = new Product("P001","Labtop",3000.0);
        Product mouse = new Product("P002","Mouse",800.0);
        order myOrder = new order("ORD001", List.of(laptop,mouse), "Customer@email.com");

        OrderCalculator calculator = new OrderCalculator();
        ShipmentFactory shipmentFactory = new ShipmentFactory();

        OrderProcessor orderProcessor = new OrderProcessor();
        InventoryService inventory = new InventoryService();
        EmailService emailer = new EmailService();
        orderProcessor.register(inventory);
        orderProcessor.register(emailer);

        System.out.println("\n--- Testing Strategy Pattern (Discounts) ---");
        double originalPrice = myOrder.getTotalPrice();
        System.out.println("Original price : " + myOrder.getTotalPrice());

        DiscountStrategy tenPercentOff =  new PercentageDiscount(10);
        double priceAfterPercentage = calculator.calculateFinalPrice(myOrder, tenPercentOff);
        System.out.println("Price with 10% Discount : " + priceAfterPercentage);

        DiscountStrategy fivePercentOff =  new FixedDiscount(500);
        double priceAfterfixed = calculator.calculateFinalPrice(myOrder, tenPercentOff);
        System.out.println("Price with 500 THB Discount : " + priceAfterPercentage);

        System.out.println("\n--- Testing Factory and Decoration Pattern (Shipment)---");
        Shipment standardShipment = shipmentFactory.CreateShipment("STANDARD");
        System.out.println("Base Shipment: " + standardShipment.getInfo() + ", cost: " + standardShipment.getCost());

        Shipment giftwarrped = new GiftwrapDecorator(standardShipment);
        System.out.println("Decoration: " + giftwarrped.getInfo() + ", cost: "+giftwarrped.getCost());

        Shipment fullyLoaded = new InsuranceDecorator(standardShipment, myOrder);
        System.out.println("Fully Decoration: "+ fullyLoaded.getInfo() + ", cost: " +fullyLoaded.getCost());

        System.out.println("\n--- Printing Final Summary ---");
        double finalPrice = priceAfterPercentage;
        double total = finalPrice+fullyLoaded.getCost();
        System.out.println("Final price after discount: "+finalPrice);
        System.out.println("Final shipment cost: "+fullyLoaded.getCost());
        System.out.println("TOTAL TO PAY: "+total);

        orderProcessor.processOrder(myOrder);
    }
}