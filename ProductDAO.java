/*
 * Name: ABDUL MUHAIMIN BIN MARZUKI
 * Student ID: S77048
 * Course: PEMBANGUNAN APLIKASI BERASASKAN WEB
 * Date: 7/4/2026
 */

package com.lab.dao;

import com.lab.model.Product;
import java.sql.*;
import java.util.*;

public class ProductDAO {
    private String jdbcURL = "jdbc:mysql://localhost:3306/CSE3023";
    private String jdbcUsername = "root";
    private String jdbcPassword = "admin";

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
    }
    // INSERT
    public void insertProduct(Product p) throws Exception {
        String sql = "INSERT INTO products (name, category, price, quantity) VALUES (?, ?, ?, ?)";
        Connection conn = getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, p.getName());
        ps.setString(2, p.getCategory());
        ps.setDouble(3, p.getPrice());
        ps.setInt(4, p.getQuantity());
        ps.executeUpdate();
        conn.close();
    }
    // SELECT ALL
    public List<Product> getAllProducts() throws Exception {
        List<Product> list = new ArrayList<>();
        Connection conn = getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM products");

        while (rs.next()) {
            list.add(new Product(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("category"),
                rs.getDouble("price"),
                rs.getInt("quantity")
            ));
        }
        conn.close();
        return list;
    }
    // DELETE
    public void deleteProduct(int id) throws Exception {
        Connection conn = getConnection();
        PreparedStatement ps = conn.prepareStatement("DELETE FROM products WHERE id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        conn.close();
    }
    public void updateProduct(Product p) throws Exception {
    String sql = "UPDATE products SET name=?, category=?, price=?, quantity=? WHERE id=?";
    Connection conn = getConnection();
    PreparedStatement ps = conn.prepareStatement(sql);
    ps.setString(1, p.getName());
    ps.setString(2, p.getCategory());
    ps.setDouble(3, p.getPrice());
    ps.setInt(4, p.getQuantity());
    ps.setInt(5, p.getId());
    ps.executeUpdate();
    conn.close();
}
}