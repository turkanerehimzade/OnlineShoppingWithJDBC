package az.project.onlineshoppingprojectwithjdbc.dao;

import az.project.onlineshoppingprojectwithjdbc.config.DatabaseConfig;
import az.project.onlineshoppingprojectwithjdbc.model.OrderItem;
import az.project.onlineshoppingprojectwithjdbc.response.OrderDetails;
import az.project.onlineshoppingprojectwithjdbc.response.PaymentInfo;

import java.sql.*;

public class OrderDao {

    public Long placeOrder(Long userId, Long addressId, String paymentMethod) throws Exception {

        String sql = "{ call PLACE_ORDER(?, ?, ?, ?) }";

        try (Connection conn = DatabaseConfig.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {

            cs.setLong(1, userId);
            cs.setLong(2, addressId);
            cs.setString(3, paymentMethod);
            cs.registerOutParameter(4, Types.NUMERIC);

            cs.execute();

            return cs.getLong(4);

        } catch (SQLException e) {
            throw new RuntimeException("ORDER_ERROR: " + e.getMessage(), e);
        }
    }

    public OrderDetails getOrderById(Long orderId) throws Exception {
        String sql = """
        SELECT 
            o.id AS order_id,
            o.user_id,
            o.address_id,
            o.total_amount,
            o.status,
            o.created_at,
            p.method AS payment_method,
            p.status AS payment_status,
            oi.product_id,
            oi.quantity,
            oi.unit_price
        FROM orders o
        LEFT JOIN payments p ON p.order_id = o.id
        LEFT JOIN order_items oi ON oi.order_id = o.id
        WHERE o.id = ?
        """;

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, orderId);

            ResultSet rs = ps.executeQuery();

            OrderDetails fullOrder = null;

            while (rs.next()) {

                if (fullOrder == null) {
                    fullOrder = new OrderDetails();
                    fullOrder.setOrderId(rs.getLong("order_id"));
                    fullOrder.setUserId(rs.getLong("user_id"));
                    fullOrder.setAddressId(rs.getLong("address_id"));
                    fullOrder.setTotalAmount(rs.getDouble("total_amount"));
                    fullOrder.setStatus(rs.getString("status"));
                    fullOrder.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

                    PaymentInfo payment = new PaymentInfo();
                    payment.setMethod(rs.getString("payment_method"));
                    payment.setStatus(rs.getString("payment_status"));
                    fullOrder.setPayment(payment);
                }

                OrderItem item = new OrderItem();
                item.setProductId(rs.getLong("product_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setUnitPrice(rs.getDouble("unit_price"));

                fullOrder.getItems().add(item);
            }

            return fullOrder;
        }
    }


}
