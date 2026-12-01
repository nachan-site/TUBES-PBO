package com.mycompany.tubes;

import java.util.*;

/**
 *
 * @author Inayah
 */
public class RecommendationProduct {
    private FurnitureInventory inventory;
    private String roomType;
    private String vibe;
    private int minBudget;
    private int maxBudget;
    private ArrayList<Furniture> recommend = new ArrayList();

    public RecommendationProduct(FurnitureInventory inventory, String roomType, String vibe, int minBudget, int maxBudget) {
        this.inventory = inventory;
        this.roomType = roomType;
        this.vibe = vibe;
        this.minBudget = minBudget;
        this.maxBudget = maxBudget;
    }
    
    public boolean matchRoomType(String roomType){
        return roomType.equals(roomType);
    }
    
    public boolean matchVibe(String vibe){
        return vibe.equals(this.vibe);
    }
    
    public boolean matchBudget(int price){
        return price >= minBudget && price <= maxBudget ;
    }
    
    public ArrayList<Furniture> getRecommendation(){
        
        for(Furniture f : inventory.getList()){
            if (matchRoomType(f.getRoomType()) || matchVibe(f.getVibe()) || matchBudget(f.getPrice())){
                recommend.add(f);
            }
        }
        return recommend;
    }
}
