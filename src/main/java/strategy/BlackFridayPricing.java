/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategy;

/**
 *
 * @author marianacarrenorangel
 */
public class BlackFridayPricing implements PricingStrategy {

    @Override
    public double calculateFinalPrice(double originalPrice) {
        return originalPrice * 0.70;
    }

    @Override
    public String getDescription() {
        return "Black Friday (30% descuento)";
    }
}
