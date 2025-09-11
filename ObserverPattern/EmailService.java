package ObserverPattern;

public class EmailService implements OrderObserver{
    public void update(order order){
        System.out.println("[Email Service] Confirmation email sent to " + order.customerEmmail() + " for order : " + order.orderID());
    }
}