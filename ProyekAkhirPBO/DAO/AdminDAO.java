package DAO;

import database.DBConnection;
import Model.Admin;
import java.sql.*;

public class AdminDAO {

    // Method login – tetap menggunakan Encapsulation dan memanfaatkan Model Admin
    public Admin login(String username, String password) {
        String sql = "SELECT * FROM admin WHERE username = ? AND password = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Admin(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("nama")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }
}