package com.mycompany.tubes;

import java.util.Locale.Category;

/**
 *
 * @author ADVAN
 */
public class Furniture implements ShowProduct {
    private String furnitureId;
    private String name;
    private Category category;
    private int price;
    private String material;
    private int stock;
    private String roomType;
    private String vibe;

    public Furniture(String furnitureId, String name, Category category, int price, String material, int stock, String roomType, String vibe) {
        this.furnitureId = furnitureId;
        this.name = name;
        this.category = category;
        this.price = price;
        this.material = material;
        this.stock = stock;
        this.roomType = roomType;
        this.vibe = vibe;
    }

    public String getFurnitureId() {
        return furnitureId;
    }

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }

    public int getPrice() {
        return price;
    }

    public String getMaterial() {
        return material;
    }

    public int getStock() {
        return stock;
    }

    public String getRoomType() {
        return roomType;
    }

    public String getVibe() {
        return vibe;
    }

    public void setPrice(int price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        }
    }
    
    public boolean isAvailable() {
        return this.stock > 0;
    }

    public boolean reduceStock(int quantity) {
        if (quantity > 0 && this.stock >= quantity) {
            this.stock -= quantity;
            return true;
        }
        return false;
    }

    public void restock(int quantity) {
        if (quantity > 0) {
            this.stock += quantity;
        }
    }
    
    @Override
    public String getProductDetails() {
        return "ID: " + furnitureId + "\n" +
               "Name: " + name + "\n" +
               "Category: " + category + "\n" +
               "Price: Rp" + price + "\n" +
               "Material: " + material + "\n" +
               "Stock: " + stock + "\n" +
               "Room Type: " + roomType + "\n" +
               "Vibe: " + vibe;
    }

    public String getSummary() {
        return String.format("%s (%s) - Rp%d [Stock: %d]", name, category, price, stock);
    }
}
