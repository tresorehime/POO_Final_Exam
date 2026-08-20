package org.example.poofinal.Dao;

import org.example.poofinal.Models.Product;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Repository
public class ProductDao {
    private static final String URL = "jdbc:postgresql://localhost:5432/stock_management";
    private static final String USER = System.getenv("DB_USER");
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public Product findById(String id) {
        String sql = "SELECT id, name, description, unit_price FROM products WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche du produit : " + id, e);
        }
    }

    public List<Product> findAll() {
        String sql = "SELECT id, name, description, unit_price FROM products";
        List<Product> products = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                products.add(mapRow(rs));
            }
            return products;
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des produits", e);
        }
    }

    public Product createProduct(Product product) {
        String sql = "INSERT INTO products (id, name, description, unit_price) VALUES (?, ?, ?, ?)";
        String id = UUID.randomUUID().toString();
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, id);
            stmt.setString(2, product.getName());
            stmt.setString(3, product.getDescription());
            stmt.setBigDecimal(4, product.getUnitPrice());
            stmt.executeUpdate();

            product.setId(id);
            return product;
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la création du produit", e);
        }
    }

    public boolean existsById(String id) {
        return findById(id) != null;
    }

    private Product mapRow(ResultSet rs) throws SQLException {
        return new Product(
                rs.getString("id"),
                rs.getString("name"),
                rs.getString("description"),
                rs.getBigDecimal("unit_price")
        );
    }

}
