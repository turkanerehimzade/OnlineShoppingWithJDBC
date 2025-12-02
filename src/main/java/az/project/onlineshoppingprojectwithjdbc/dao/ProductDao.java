package az.project.onlineshoppingprojectwithjdbc.dao;

import az.project.onlineshoppingprojectwithjdbc.config.DatabaseConfig;
import az.project.onlineshoppingprojectwithjdbc.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDao {

    public void save(Product p) throws Exception {

        String sql = """
                    INSERT INTO products (category_id, name, description, unit_price, quantity)
                    VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, p.getCategoryId());
            ps.setString(2, p.getName());
            ps.setString(3, p.getDescription());
            ps.setDouble(4, p.getUnitPrice());
            ps.setInt(5, p.getQuantity());

            ps.executeUpdate();
        }
    }

    public List<Product> findAll() throws Exception {
        String sql = "SELECT * FROM products";
        List<Product> list = new ArrayList<>();

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public Product findById(Long id) throws Exception {
        String sql = "SELECT * FROM products WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }
        }
        return null;
    }

    public void update(Product p) throws Exception {

        String sql = """
                    UPDATE products
                    SET category_id = ?, name = ?, description = ?, unit_price = ?, quantity = ?
                    WHERE id = ?
                """;

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, p.getCategoryId());
            ps.setString(2, p.getName());
            ps.setString(3, p.getDescription());
            ps.setDouble(4, p.getUnitPrice());
            ps.setInt(5, p.getQuantity());
            ps.setLong(6, p.getId());

            ps.executeUpdate();
        }
    }

    public void delete(Long id) throws Exception {
        String sql = "DELETE FROM products WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }

    private Product mapRow(ResultSet rs) throws Exception {
        Product p = new Product();
        p.setId(rs.getLong("id"));
        p.setCategoryId(rs.getLong("category_id"));
        p.setName(rs.getString("name"));
        p.setDescription(rs.getString("description"));
        p.setUnitPrice(rs.getDouble("unit_price"));
        p.setQuantity(rs.getInt("quantity"));
        return p;
    }
}
