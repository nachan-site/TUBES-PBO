package model;

import java.util.ArrayList;

/**
 * CompareProduct model for comparing selected furniture items.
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
        if (product == null) {
            return;
        }
        for (Furniture item : this.products) {
            if (item.getFurnitureId() == product.getFurnitureId()) {
                return;
            }
        }
        this.products.add(product);
    }

    public void removeProduct(Furniture product) {
        if (product == null) {
            return;
        }
        removeProductById(product.getFurnitureId());
    }

    public void removeProductById(int furnitureId) {
        this.products.removeIf(item -> item.getFurnitureId() == furnitureId);
    }

    public ArrayList<Furniture> getComparisonProduct() {
        return this.products;
    }
}
