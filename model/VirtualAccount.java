package com.mycompany.furnifyv1.model;
import java.util.concurrent.ThreadLocalRandom;
/**
 *
 * @author Inayah
 */
public class VirtualAccount extends Payment {
    private String vaNumber;
    
    public VirtualAccount(String paymentId, Order order, int amount, String vaNumber){
        super(paymentId, order, amount);
        this.vaNumber = vaNumber;
    }

    public void setVaNumber(String vaNumber) {
        this.vaNumber = vaNumber;
    }  
    
    public String generateVaNumber(){
        long random = ThreadLocalRandom.current().nextLong(1_000_000_000_000L);
        return "8808" + String.format("%012d", random);
    }
    
    @Override
    public String getMethodName(){
        return "Virtual Account";
    }
    
    @Override
    protected boolean isPaymentTargetValid(){
        return vaNumber != null && vaNumber.matches("\\d{16}");
    }
}
