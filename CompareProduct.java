package com.mycompany.tubes;

import java.util.ArrayList;

/**
 *
 * @author ADVAN
 */

public class CompareProduct {
    private ArrayList<Furniture> products;

    public CompareProduct(ArrayList<Furniture> products) {
        if (products != null) {
            this.products = products;
        } else {
            this.products = new ArrayList<>();
        }
    }

    public void addProduct(Furniture product) {
        this.products.add(product);
    }

    public void removeProduct(Furniture product) {
        this.products.remove(product);
    }

    public ArrayList<Furniture> getComparisonProduct() {
        return this.products;
    }
}
