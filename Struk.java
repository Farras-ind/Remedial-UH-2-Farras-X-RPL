package com.mycompany.struk;

import java.util.ArrayList;

public class Struk {

    public static void main(String[] args) {

        ArrayList<Product> listProduk = new ArrayList<>();

        listProduk.add(new Food("Nasi Goreng (Food)", 20000));
        listProduk.add(new Drink("Es Teh (Drink)", 5000));
        listProduk.add(new Snack("Keripik (Snack)", 10000));

        double totalBelanja = 0;

        System.out.println("=== Struk Pembelian ===");

        for (Product p : listProduk) {
            double hargaAkhir = p.getTotalPrice();
            totalBelanja += hargaAkhir;

            System.out.printf("%-20s Harga: %-7.0f Total: %.0f%n",
                    p.getName(), p.price, hargaAkhir);
        }

        System.out.println();
        System.out.println("Total Belanja: " + (int) totalBelanja);
    }
}
