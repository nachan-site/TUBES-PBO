/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author maghfiranoura
 */
public class Customer {
    private int customerId;
    private String name;
    private String email;
    private String passwordHash;
    private String address;
    private Cart cart;
    private Wishlist wishlist;
    private RoomCollection roomCollect;
    
    public Customer(int customerId, String name, String email, String passwordHash, String address) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
        this.address = address;
    }
    
    public int getCustomerId() {
        return customerId;
    }
    
    public String getName() {
        return name;
    }
    
    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }
    
    public void updateProfile(String name, String email, String address) {
        this.name = name;
        this.email = email;
        this.address = address;
    }
    
    public void getCustomerDetails() {
        System.out.println("=== Detail Customer ===");
        System.out.println("ID      : " + customerId);
        System.out.println("Nama    : " + name);
        System.out.println("Email   : " + email);
        System.out.println("Alamat  : " + address);
        
    }
    
    public void showCart(Cart cart) {
        if(cart != null && !cart.getCart().isEmpty()) {
            cart.printSubTotal();
        } else {
            System.out.println("Keranjang masih kosong");
        }
    }
    
    public void showOrder(Order order) {
        if(order != null) {
            System.out.println("=== Detail Pesanan ===");
            System.out.println(order.getOrderDetails());
        } else {
            System.out.println("Tidak ada data pesanan");
        }
    }
    
    public void showWishlist(Wishlist wishlist) {
        System.out.println("=== Wishlist " + name + " ===");
        if(wishlist != null && !wishlist.getFavorites().isEmpty()) {
            for(Furniture f : wishlist.getFavorites()) {
                System.out.println("- " + f.getName() + "(Rp" + f.getPrice() + ")");
            } 
        } else {
            System.out.println("Wishlist masih kosong");
        }
    }
    
    
            
            
    
}
