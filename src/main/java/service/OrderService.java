/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import factory.ProductFactory;
import model.Product;
import observer.OrderObserver;
import observer.OrderSubject;
import strategy.PricingStrategy;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author marianacarrenorangel
 */
public class OrderService implements OrderSubject {

   
    private List<OrderObserver> observers = new ArrayList<>();
    private List<Product> products = new ArrayList<>();

    private String orderId;
    private String status;
    private PricingStrategy pricingStrategy;

    
    public OrderService(String orderId, PricingStrategy pricingStrategy) {
        this.orderId = orderId;
        this.status = "CREATED";
        this.pricingStrategy = pricingStrategy;
    }

    
    @Override
    public void subscribe(OrderObserver observer) {
        observers.add(observer);
    }

    @Override
    public void unsubscribe(OrderObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String orderId, String oldStatus, String newStatus) {
        for (OrderObserver observer : observers) {
            observer.update(orderId, oldStatus, newStatus);
        }
    }

    public void changeStatus(String newStatus) {
        String oldStatus = this.status;
        this.status = newStatus;
        notifyObservers(orderId, oldStatus, newStatus);
    }


    public void addProduct(String type, String name, double price) {
        Product product = ProductFactory.createProduct(type, name, price);
        products.add(product);
    }

    public double calculateTotal() {
        double total = 0;

        for (Product product : products) {
            total += product.getBasePrice();
        }

        return pricingStrategy.calculateFinalPrice(total);
    }

    public void setPricingStrategy(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

   
    public void printSummary() {
        System.out.println("----- RESUMEN DEL PEDIDO -----");
        System.out.println("ID: " + orderId);
        System.out.println("Estado: " + status);

        for (Product product : products) {
            System.out.println("- " + product.getDescription());
        }

        System.out.println("Total con descuento: $" + calculateTotal());
        System.out.println("-------------------------------");
    }
}