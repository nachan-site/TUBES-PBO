package model;


/**
 *
 * @author Inayah
 */
public class OrderDetail {
    private int orderDetailId;
    private Furniture furniture;
    private int quantity;
    private int unitPrice;

    public OrderDetail(int orderDetailId, Furniture furniture, int quantity, int unitPrice) {
        this.orderDetailId = orderDetailId;
        this.furniture = furniture;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public int getOrderDetailId() {
        return orderDetailId;
    }

    public Furniture getFurniture() {
        return furniture;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getUnitPrice() {
        return unitPrice;
    }

    public int getSubTotal() {
        return quantity*unitPrice;
    }

    public void setOrderDetailId(int orderDetailId) {
        this.orderDetailId = orderDetailId;
    }

    public void setFurniture(Furniture furniture) {
        this.furniture = furniture;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setUnitPrice(int unitPrice) {
        this.unitPrice = unitPrice;
    }
    
}
