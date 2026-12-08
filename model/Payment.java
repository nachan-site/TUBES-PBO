package com.mycompany.furnifyv1.model;
import java.util.Date;

/**
 *
 * @author Inayah
 */
public abstract class Payment {
    private String paymentId;
    private Order order;
    private int amount;
    private Date paymentDate;
    private String paymentStatus;

    public Payment(String paymentId, Order order, int amount) {
        this.paymentId = paymentId;
        this.order = order;
        this.amount = amount;
        this.paymentDate = new Date();
        this.paymentStatus = "pending";
    }

    public String getPaymentId() {
        return paymentId;
    }

    public Order getOrder() {
        return order;
    }

    public int getAmount() {
        return amount;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }
    
    public boolean processPayment(){
        if (!paymentStatus.equals("pending")){
            return false;
        }
        
        if (!isPaymentTargetValid()) {
            paymentStatus = "failed";
            return false;
        }
        
        paymentStatus = "processing";
        return true;
    }
    
    public boolean verifyPayment(){
        if (!paymentStatus.equals("pending")){
            return false;
        }
        paymentStatus = "success";
        paymentDate = new Date();
        return true;
    }
    
    public boolean isPaymentSuccess(){
        return paymentStatus.equals("success");
    }
    
    protected abstract boolean isPaymentTargetValid();
    
    public abstract String getMethodName();
   
}
