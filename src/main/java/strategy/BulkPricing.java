/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategy;

/**
 *
 * @author marianacarrenorangel
 */
public class BulkPricing implements PricingStrategy {

    private int quantity;

    public BulkPricing(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public double calculateFinalPrice(double originalPrice) {

        if (quantity >= 10) {
            return originalPrice * 0.85; 
        }

        return originalPrice;
    }

    @Override
    public String getDescription() {
        return "Descuento por volumen";
    }
}
