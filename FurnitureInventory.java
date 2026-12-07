package com.mycompany.tubes;

/**
 *
 * @author ADVAN
 */
public class FurnitureInventory {
    private ArrayList<Furniture> furniture;

    public FurnitureInventory() {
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
