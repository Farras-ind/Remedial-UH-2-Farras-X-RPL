package com.mycompany.struk;

public class Food extends Product {

    public Food(String name, double price) {
        super(name, price);
    }

    @Override
    public double getTotalPrice() {
        return price - (price * 0.10); // diskon 10%
    }
}
