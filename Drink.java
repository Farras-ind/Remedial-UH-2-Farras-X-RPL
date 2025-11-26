package com.mycompany.struk;

public class Drink extends Product {

    public Drink(String name, double price) {
        super(name, price);
    }

    @Override
    public double getTotalPrice() {
        return price + (price * 0.05); // pajak 5%
    }
}
