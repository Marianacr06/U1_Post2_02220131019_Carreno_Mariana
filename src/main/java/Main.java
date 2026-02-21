/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import observer.EmailNotifier;
import observer.SMSNotifier;
import observer.LogNotifier;
import service.OrderService;
import strategy.MemberPricing;
import strategy.BlackFridayPricing;
import strategy.PricingStrategy;
/**
 *
 * @author marianacarrenorangel
 */
public class Main {
    public static void main(String[] args) {

        PricingStrategy strategy = new MemberPricing();

      
        OrderService order = new OrderService("ORD-001", strategy);

        
        order.subscribe(new EmailNotifier());
        order.subscribe(new SMSNotifier());
        order.subscribe(new LogNotifier());

        
        order.addProduct("ELECTRONICS", "Laptop", 1000);
        order.addProduct("CLOTHING", "Camisa", 50);
        order.addProduct("FOOD", "Pan", 10);

        
        order.changeStatus("PROCESSING");
        order.changeStatus("SHIPPED");
        order.changeStatus("DELIVERED");

        
        order.printSummary();

        
        System.out.println("\nAplicando Black Friday...\n");

        order.setPricingStrategy(new BlackFridayPricing());

        order.printSummary();
    }
}