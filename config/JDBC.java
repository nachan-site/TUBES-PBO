package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
/**
 *
 * @author Inayah
 */
public class JDBC {
    private static final String URL = "jdbc:mysql://localhost:3306/furnify";    
    private static final String USER = "root";
    private static final String PASSWORD = "";
    
    private Connection con;
    private Statement stmt;
    
    public boolean isConnected;
    public String message;
    
    public JDBC(){
        try{
            con = getConnection();
            stmt = con.createStatement();
            isConnected = true;
            message = "DB connected";
        } catch (SQLException e){
            isConnected = false;
            message = e.getMessage();
        }
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL Driver berhasil ditemukan!");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver tidak ditemukan!");
            e.printStackTrace();
            throw new SQLException(e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
    public Connection getCon(){
        return con;
    }
    
    public void disconnect(){
        try {
            if (stmt != null && !stmt.isClosed()){
                stmt.close();
            }
            
            if (con != null && !con.isClosed()){
                con.close();
            }
            
            isConnected = false;
            message = "DB disconnected";
        } catch (SQLException e ){
            message = e.getMessage();
        }
    }
    
    public int runQuery(String query){
        int result = -1;
        if (!isConnected || stmt == null){
            message = "DB not connected";
            return result;
        }
        
        try {
            result = stmt.executeUpdate(query);
            message = "info: "+result+" rows affected";
        }catch (SQLException e){
            message = e.getMessage();
        }
        return result;
    }
    
    public ResultSet getQuery(String query){
        ResultSet rs = null;
        if (!isConnected || stmt == null){
            message = "DB not connected";
            return null;
        }
        
        try{
            rs = stmt.executeQuery(query);
            message = "Query OK";
        } catch (SQLException e){
            message = e.getMessage();
        }
        return rs;
    }
    
    public PreparedStatement prepareStatement(String sql) throws SQLException {
        if (con == null || con.isClosed()){
            con = getConnection();
        }
        return con.prepareStatement(sql);
    }
    
    public ResultSet getData(String query) {
    return getQuery(query);
}
}
