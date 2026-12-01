package com.mycompany.tubes;

import java.util.ArrayList;

/**
 *
 * @author Inayah
 */
public class SearchService {
    //private FurnitureInventory inventory;
    private ArrayList<Furniture> searchList = new ArrayList();
    private ArrayList<Furniture> result = new ArrayList();
    
    public SearchService(FurnitureInventory inventory) {
        searchList = inventory.getList();
    }
            
    public void filterByCategory(String category){
        for (Furniture f : searchList){
            if (f.getCategory().equals(category)){
                result.add(f);
                System.out.println(f);
            }
        }
    }
    // by range
    public void filterByPrice(int priceMin, int priceMax){
        for (Furniture f : searchList){
            if (f.getPrice() >= priceMin && f.getPrice() <= priceMax){
                result.add(f);
                System.out.println(f);
            }
        }
    }
    // by minimun or maximum price
    public void filterByPrice(int price){
        for (Furniture f : searchList){
            
            if (price <0){
                //price is the max
                if (f.getPrice() <= Math.abs(price)){
                    result.add(f);
                    System.out.println(f);
                }   
            } else {
                //price is the min
                if (f.getPrice() >= price){
                    result.add(f);
                    System.out.println(f);
                }
            }
        }
    }
    
        
    public ArrayList<Furniture> getResult(){
        return result;
    }
}
