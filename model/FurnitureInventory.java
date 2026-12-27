package model;

import java.util.ArrayList;

/**
 * FurnitureInventory model wrapping a list of Furniture items.
 */
public class FurnitureInventory extends Furniture {
    private ArrayList<Furniture> furniture;

    public FurnitureInventory() {
        super(0, "Default Inventory", null, 0, "-", 0, "-", "-", "");
        this.furniture = new ArrayList<>();
    }

    public FurnitureInventory(int furnitureId, String name, Category category, int price,
                              String material, int stock, String roomType, String vibe, String imagePath) {
        super(furnitureId, name, category, price, material, stock, roomType, vibe, imagePath);
        this.furniture = new ArrayList<>();
    }

    public ArrayList<Furniture> getList() {
        return this.furniture;
    }

    public void addList(Furniture furniture) {
        this.furniture.add(furniture);
    }

    public void deleteList(int furnitureId) {
        this.furniture.removeIf(item -> item.getFurnitureId() == furnitureId);
    }
}
