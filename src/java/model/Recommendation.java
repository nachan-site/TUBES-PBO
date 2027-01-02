package model;

import java.util.*;

/**
 *
 * @author Inayah
 */
public class Recommendation {
    private ArrayList<Furniture> inventory;
    private String roomType;
    private String vibe;
    private int minBudget;
    private int maxBudget;
    private ArrayList<Furniture> recommend = new ArrayList();

    public Recommendation(ArrayList<Furniture> inventory, String roomType, String vibe, int minBudget, int maxBudget) {
        this.inventory = inventory;
        this.roomType = roomType;
        this.vibe = vibe;
        this.minBudget = minBudget;
        this.maxBudget = maxBudget;
    }
    
    public boolean matchRoomType(String roomType){
        return (this.roomType == null|| this.roomType.trim().isEmpty()) || (roomType != null && roomType.trim().equalsIgnoreCase(this.roomType.trim()));
    }
    
    public boolean matchVibe(String vibe){
        return (this.vibe == null || this.vibe.trim().isEmpty()) || (vibe.equals(this.vibe) && vibe.trim().equalsIgnoreCase(this.vibe.trim()));
    }
    
    public boolean matchBudget(int price){
        int effectiveMax;
        if (maxBudget <= 0){
            effectiveMax = Integer.MAX_VALUE;
        } else {
            effectiveMax = maxBudget;
        }
        return price >= minBudget && price <= effectiveMax;
    }
    
    public ArrayList<Furniture> getRecommendation(){
        recommend.clear();
        if (inventory == null || inventory == null) {
            return recommend;
        }
        for(Furniture f : inventory){
            if (matchRoomType(f.getRoomType()) && matchVibe(f.getVibe()) && matchBudget(f.getPrice())){
                recommend.add(f);
            }
        }
        return recommend;
    }
}