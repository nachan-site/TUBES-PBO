/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import model.User;
/**
 *
 * @author Inayah
 */
public class UserDAO {
    public User validate(String email, String password) {
        // data user
        if ("naya@gmail.com".equals(email) && "nayuy14".equals(password)) {
            return new User(1, "naya@gmail.com", "Naya");
        } else if ("noura@gmail.com".equals(email) && "678910".equals(password)) {
            return new User(2, "noura@gmail.com", "Noura");
        } else if ("jeff@gmail.com".equals(email) && "111213".equals(password)) {
            return new User(3, "jeff@gmail.com", "Jeff");
        } else if ("ayyasy@gmail.com".equals(email) && "141516".equals(password)) {
            return new User(4, "ayyasy@gmail.com", "Ayyasy");
        }
        return null; // login gagal
    }
}
