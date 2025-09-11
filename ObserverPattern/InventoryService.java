package ObserverPattern;

public class InventoryService implements OrderObserver{
    public void update(order order){
        System.out.println("Inventory for order " + order.orderID());
    }
}