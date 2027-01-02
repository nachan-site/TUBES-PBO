package DAO;

/**
 *
 * @author Inayah
 */

import config.JDBC;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Category;
import model.Furniture;
import model.OrderDetail;

public class OrderDetailDAO {

    public List<OrderDetail> getByOrderId(int orderId) {
        List<OrderDetail> details = new ArrayList<>();
        JDBC db = new JDBC();
        if (db.isConnected) {
            try {
                String sql = "SELECT od.order_detail_id, od.furniture_id, od.quantity, od.unit_price, "
                        + "f.name, f.material, f.stock, f.room_type, f.vibe, f.image_path, "
                        + "c.category_id, c.category_name "
                        + "FROM order_detail od "
                        + "JOIN furniture f ON od.furniture_id = f.furniture_id "
                        + "LEFT JOIN category c ON f.category_id = c.category_id "
                        + "WHERE od.order_id = " + orderId;
                ResultSet rs = db.getData(sql);
                while (rs.next()) {
                    Category category = null;
                    int catId = rs.getInt("category_id");
                    if (!rs.wasNull()) {
                        category = new Category();
                        category.setCategoryId(catId);
                        category.setCategoryName(rs.getString("category_name"));
                    }

                    Furniture furniture = new Furniture(
                            rs.getInt("furniture_id"),
                            rs.getString("name"),
                            category,
                            rs.getInt("unit_price"),
                            rs.getString("material"),
                            rs.getInt("stock"),
                            rs.getString("room_type"),
                            rs.getString("vibe"),
                            rs.getString("image_path")
                    );

                    OrderDetail od = new OrderDetail(
                            rs.getInt("order_detail_id"),
                            furniture,
                            rs.getInt("quantity"),
                            rs.getInt("unit_price")
                    );
                    details.add(od);
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
        return details;
    }

    public void addOrderDetail(int orderId, int furnitureId, int quantity, int unitPrice) {
        JDBC db = new JDBC();
        if (db.isConnected) {
            try {
                String sql = "INSERT INTO order_detail (order_id, furniture_id, quantity, unit_price) VALUES ("
                        + orderId + ", " + furnitureId + ", " + quantity + ", " + unitPrice + ")";
                db.runQuery(sql);
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
    }
}
