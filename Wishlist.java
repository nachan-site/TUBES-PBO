/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tubes;

import java.util.ArrayList;

/**
 *
 * @author maghfiranoura
 */
public class Wishlist {
    private String wishlistId;
    private ArrayList<Furniture> furnitureList = new ArrayList<>();
    
    public Wishlist(String wishlistId) {
        this.wishlistId = wishlistId;
    }
    
    public String getWishlistId() {
        return wishlistId;
    }
    
    public void addFavorite(Furniture furniture) {
        if(!furnitureList.contains(furniture)) {
            furnitureList.add(furniture);
        }
    }
    
    public void removeFavorite(Furniture furniture) {
        furnitureList.remove(furniture);
    }
    
    public ArrayList<Furniture> getFavorites() {
        return furnitureList;
    }
    
}
