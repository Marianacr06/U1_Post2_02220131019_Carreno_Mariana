/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategy;

/**
 *
 * @author marianacarrenorangel
 */
public class MemberPricing implements PricingStrategy {

    @Override
    public double calculateFinalPrice(double originalPrice) {
        return originalPrice * 0.90;
    }

    @Override
    public String getDescription() {
        return "Descuento miembro (10%)";
    }
}