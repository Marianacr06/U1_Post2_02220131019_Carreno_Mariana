/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author marianacarrenorangel
 */
public class Food extends Product {

    private int expirationDays;

    public Food(String name, double basePrice, int expirationDays) {
        super(name, basePrice, "Food");
        this.expirationDays = expirationDays;
    }

    @Override
    public double calculateShipping() {
        return basePrice * 0.01;
    }

    @Override
    public String getDescription() {
        return name + " [Comida] - Vence en: "
                + expirationDays + " días";
    }
}
