package DAO;

import config.JDBC;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import model.Category;
import model.Furniture;

/**
 * Data Access Object for Furniture CRUD, stock, and search operations.
 */
public class FurnitureDAO {

    private static final String BASE_SELECT =
            "SELECT f.furniture_id, f.name, f.category_id, f.price, f.material, f.stock, "
            + "f.room_type, f.vibe, f.image_path, c.category_name, c.description "
            + "FROM furniture f "
            + "LEFT JOIN category c ON f.category_id = c.category_id";

    private Furniture mapRow(ResultSet rs) throws SQLException {
        Category category = null;
        int categoryId = rs.getInt("category_id");
        if (!rs.wasNull()) {
            category = new Category(
                    categoryId,
                    rs.getString("category_name"),
                    rs.getString("description")
            );
        }
        return new Furniture(
                rs.getInt("furniture_id"),
                rs.getString("name"),
                category,
                rs.getInt("price"),
                rs.getString("material"),
                rs.getInt("stock"),
                rs.getString("room_type"),
                rs.getString("vibe"),
                rs.getString("image_path")
        );
    }

    public int insertFurniture(Furniture furniture) {
        String sql = "INSERT INTO furniture (name, category_id, price, material, stock, room_type, vibe, image_path) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = JDBC.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, furniture.getName());
            ps.setInt(2, furniture.getCategory().getCategoryId());
            ps.setInt(3, furniture.getPrice());
            ps.setString(4, furniture.getMaterial());
            ps.setInt(5, furniture.getStock());
            ps.setString(6, furniture.getRoomType());
            ps.setString(7, furniture.getVibe());
            ps.setString(8, furniture.getImagePath());

            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public ArrayList<Furniture> getAllFurniture() {
        ArrayList<Furniture> list = new ArrayList<>();
        String sql = BASE_SELECT + " ORDER BY f.furniture_id ASC";
        try (Connection con = JDBC.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Furniture getFurnitureById(int furnitureId) {
        String sql = BASE_SELECT + " WHERE f.furniture_id = ?";
        try (Connection con = JDBC.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, furnitureId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateFurniture(Furniture furniture) {
        String sql = "UPDATE furniture SET name = ?, category_id = ?, price = ?, material = ?, "
                + "stock = ?, room_type = ?, vibe = ?, image_path = ? WHERE furniture_id = ?";
        try (Connection con = JDBC.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, furniture.getName());
            ps.setInt(2, furniture.getCategory().getCategoryId());
            ps.setInt(3, furniture.getPrice());
            ps.setString(4, furniture.getMaterial());
            ps.setInt(5, furniture.getStock());
            ps.setString(6, furniture.getRoomType());
            ps.setString(7, furniture.getVibe());
            ps.setString(8, furniture.getImagePath());
            ps.setInt(9, furniture.getFurnitureId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteFurniture(int furnitureId) {
        String sql = "DELETE FROM furniture WHERE furniture_id = ?";
        try (Connection con = JDBC.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, furnitureId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean restockFurniture(int furnitureId, int quantity) {
        if (quantity <= 0) {
            return false;
        }
        String sql = "UPDATE furniture SET stock = stock + ? WHERE furniture_id = ?";
        try (Connection con = JDBC.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, quantity);
            ps.setInt(2, furnitureId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean reduceStockFurniture(int furnitureId, int quantity) {
        if (quantity <= 0) {
            return false;
        }
        String sql = "UPDATE furniture SET stock = stock - ? WHERE furniture_id = ? AND stock >= ?";
        try (Connection con = JDBC.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, quantity);
            ps.setInt(2, furnitureId);
            ps.setInt(3, quantity);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public ArrayList<Furniture> searchFurniture(String categoryName, Integer priceMin, Integer priceMax) {
        ArrayList<Furniture> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder(BASE_SELECT + " WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (categoryName != null && !categoryName.trim().isEmpty()) {
            sql.append(" AND LOWER(c.category_name) LIKE LOWER(?)");
            params.add("%" + categoryName.trim() + "%");
        }
        if (priceMin != null) {
            sql.append(" AND f.price >= ?");
            params.add(priceMin);
        }
        if (priceMax != null) {
            sql.append(" AND f.price <= ?");
            params.add(priceMax);
        }
        sql.append(" ORDER BY f.furniture_id ASC");

        try (Connection con = JDBC.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                Object param = params.get(i);
                if (param instanceof Integer) {
                    ps.setInt(i + 1, (Integer) param);
                } else {
                    ps.setString(i + 1, (String) param);
                }
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
