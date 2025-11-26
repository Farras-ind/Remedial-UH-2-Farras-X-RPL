package com.mycompany.struk;

public class Snack extends Product {

    public Snack(String name, double price) {
        super(name, price);
    }

    @Override
    public double getTotalPrice() {
        double diskon = price - (price * 0.05);  
        return diskon + (diskon * 0.02); // pajak 2%
    }
}
