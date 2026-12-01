package com.mycompany.tubes;

/**
 *
 * @author Inayah
 */
public class OrderDetail {
    private String orderDetailId;
    private Furniture furniture;
    private int quantity;
    private int unitPrice;

    public OrderDetail(String orderDetailId, Furniture furniture, int quantity, int unitPrice) {
        this.orderDetailId = orderDetailId;
        this.furniture = furniture;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getOrderDetailId() {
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

    public void setOrderDetailId(String orderDetailId) {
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
