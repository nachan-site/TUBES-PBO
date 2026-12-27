package model;

/**
 * Furniture model implementing ShowProduct.
 */
public class Furniture implements ShowProduct {
    private int furnitureId;
    private String name;
    private Category category;
    private int price;
    private String material;
    private int stock;
    private String roomType;
    private String vibe;
    private String imagePath;

    public Furniture() {
    }

    public Furniture(String name, Category category, int price, String material,
                     int stock, String roomType, String vibe, String imagePath) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.material = material;
        this.stock = stock;
        this.roomType = roomType;
        this.vibe = vibe;
        this.imagePath = imagePath;
    }

    public Furniture(int furnitureId, String name, Category category, int price, String material,
                     int stock, String roomType, String vibe, String imagePath) {
        this.furnitureId = furnitureId;
        this.name = name;
        this.category = category;
        this.price = price;
        this.material = material;
        this.stock = stock;
        this.roomType = roomType;
        this.vibe = vibe;
        this.imagePath = imagePath;
    }

    public int getFurnitureId() {
        return furnitureId;
    }

    public void setFurnitureId(int furnitureId) {
        this.furnitureId = furnitureId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        }
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public String getVibe() {
        return vibe;
    }

    public void setVibe(String vibe) {
        this.vibe = vibe;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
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
               "Category: " + (category != null ? category.getCategoryName() : "-") + "\n" +
               "Price: Rp" + price + "\n" +
               "Material: " + material + "\n" +
               "Stock: " + stock + "\n" +
               "Room Type: " + roomType + "\n" +
               "Vibe: " + vibe + "\n" +
               "Image Path: " + (imagePath != null ? imagePath : "-");
    }

    public String getSummary() {
        return String.format("%s (%s) - Rp%d [Stock: %d]",
                name,
                category != null ? category.getCategoryName() : "-",
                price,
                stock);
    }
}
