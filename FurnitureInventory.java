package com.mycompany.tubes;

import java.util.ArrayList;

/**
 *
 * @author ADVAN
 */
public class FurnitureInventory extends Furniture {
    private ArrayList<Furniture> furniture;

    public FurnitureInventory() {
        super("INV-00", "Default Inventory", null, 0, "-", 0, "-", "-");
        this.furniture = new ArrayList<>();
    }

    public FurnitureInventory(String furnitureId, String name, Category category, int price,
                              String material, int stock, String roomType, String vibe) {
        super(furnitureId, name, category, price, material, stock, roomType, vibe);
        this.furniture = new ArrayList<>();
    }

    public ArrayList<Furniture> getList() {
        return this.furniture;
    }

    public void addList(Furniture furniture) {
        this.furniture.add(furniture);
    }

    public void deleteList(String furnitureId) {
        this.furniture.removeIf(item -> item.getFurnitureId().equals(furnitureId));
    }
}
