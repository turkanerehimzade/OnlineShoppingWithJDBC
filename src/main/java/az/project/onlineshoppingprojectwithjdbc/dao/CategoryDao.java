package az.project.onlineshoppingprojectwithjdbc.dao;

import az.project.onlineshoppingprojectwithjdbc.config.DatabaseConfig;
import az.project.onlineshoppingprojectwithjdbc.model.Category;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoryDao {

    public void save(Category c) {
        String sql = "INSERT INTO categories(name, description) VALUES (?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setString(2, c.getDescription());
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("DB_ERROR: " + e.getMessage());
        }
    }

    public List<Category> findAll() {
        String sql = "SELECT * FROM categories";
        List<Category> list = new ArrayList<>();

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Category c = new Category();
                c.setId(rs.getLong("id"));
                c.setName(rs.getString("name"));
                c.setDescription(rs.getString("description"));
                list.add(c);
            }
            return list;

        } catch (Exception e) {
            throw new RuntimeException("DB_ERROR: " + e.getMessage());
        }
    }

    public Category findById(Long id) {
        String sql = "SELECT * FROM categories WHERE id=?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Category c = new Category();
                c.setId(rs.getLong("id"));
                c.setName(rs.getString("name"));
                c.setDescription(rs.getString("description"));
                return c;
            }
            return null;
        } catch (Exception e) {
            throw new RuntimeException("DB_ERROR: " + e.getMessage());
        }
    }

    public void update(Category c) {
        String sql = "UPDATE categories SET name=?, description=? WHERE id=?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setString(2, c.getDescription());
            ps.setLong(3, c.getId());

            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new RuntimeException("Category not found");
            }
        } catch (Exception e) {
            throw new RuntimeException("DB_ERROR: " + e.getMessage());
        }
    }

    public void delete(Long id) {
        String sql = "DELETE FROM categories WHERE id=?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new RuntimeException("Category not found");
            }
        } catch (Exception e) {
            throw new RuntimeException("DB_ERROR: " + e.getMessage());
        }
    }
}
