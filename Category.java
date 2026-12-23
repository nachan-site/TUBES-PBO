package com.mycompany.tubes;

/**
 *
 * @author ADVAN
 */
public class Category extends Furniture {
    private String categoryId;
    private String categoryName;
    private String description;

    public Category(String categoryId, String categoryName, String description, String furnitureId, String name, Category category, int price, String material, int stock, String roomType, String vibe) {
        super(furnitureId, name, category, price, material, stock, roomType, vibe);
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.description = description;
    }    

    public String getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return categoryName != null ? categoryName : "-";
    }
}    
