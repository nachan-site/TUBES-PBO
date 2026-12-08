package com.mycompany.furnifyv1.model;

/**
 *
 * @author Inayah
 */
public class Ewallet extends Payment {
    private final String phoneNumber;
    
    public Ewallet(String paymentId, Order order, int amount, String phoneNumber){
        super(paymentId, order, amount);
        this.phoneNumber = phoneNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    //masked digit 5 sampai 8
    public String getMaskedPhoneNumber(){
        if (phoneNumber == null || phoneNumber.length() < 8){
            return "****";
        }
        return phoneNumber.substring(0,4) + "****" + phoneNumber.substring(8,12);
    }
    
    @Override
    public String getMethodName(){
        return "E-Wallet";
    }
    
    @Override
    protected boolean isPaymentTargetValid(){
        return phoneNumber != null && phoneNumber.matches("08\\d{8,11}");
    }
    
}
