package mylibrary.db;

import java.sql.*;

public class Database {
    private static final String URL = "jdbc:mysql://localhost:3306/mylibrary"; // your path
    private static final String USER = "root";  // your username
    private static final String PASSWORD = "egemen3524"; // your password

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static String checkLogin(String username, String password) {
        String sql = "SELECT userType FROM userinfo WHERE username=? AND password=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int userType = rs.getInt("userType");
                return userType == 1 ? "admin" : "user";
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
