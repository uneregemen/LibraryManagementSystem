package mylibrary.gui;

import mylibrary.db.Database;
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {
        setTitle("Login");
        setSize(350, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 1));

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        JPanel userPanel = new JPanel(new BorderLayout());
        userPanel.add(new JLabel("Username:"), BorderLayout.WEST);
        userPanel.add(usernameField, BorderLayout.CENTER);

        JPanel passPanel = new JPanel(new BorderLayout());
        passPanel.add(new JLabel("Password:"), BorderLayout.WEST);
        passPanel.add(passwordField, BorderLayout.CENTER);

        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(e -> login());

        add(userPanel);
        add(passPanel);
        add(new JPanel()); // spacer panel
        add(loginButton);

        setVisible(true);
    }

    private void login() {
        String username = usernameField.getText().trim();
        String password = String.valueOf(passwordField.getPassword()).trim();

        try (Connection conn = Database.getConnection();
             CallableStatement stmt = conn.prepareCall("{CALL loginUser(?, ?, ?)}")) {

            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.registerOutParameter(3, Types.VARCHAR);

            stmt.execute();

            String userType = stmt.getString(3);

            if (userType == null) {
                JOptionPane.showMessageDialog(this, "Invalid username or password.");
                return;
            }

            if (userType.equals("1")) {
                JOptionPane.showMessageDialog(this, "Admin login successful.");
                dispose();
                new AdminDashboard();
            } else if (userType.equals("2")) {
                JOptionPane.showMessageDialog(this, "User login successful.");

                // Show popup BEFORE opening the dashboard
                JOptionPane.showMessageDialog(this,
                        getUpcomingReleasesMessage(),
                        "Upcoming Releases",
                        JOptionPane.INFORMATION_MESSAGE);

                dispose();
                new UserDashboard(username);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid user type.");
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }

    private String getUpcomingReleasesMessage() {
        StringBuilder sb = new StringBuilder();
        try (Connection conn = Database.getConnection();
             CallableStatement stmt = conn.prepareCall("{CALL getUpcomingReleases()}")) {

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String title = rs.getString("title");
                Date date = rs.getDate("releaseDate");
                sb.append("- ").append(title).append(" (Releases on: ").append(date).append(")\n");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        if (sb.length() == 0) {
            return "No upcoming wishlist releases within the next 7 days.";
        }

        return "Upcoming wishlist releases:\n\n" + sb.toString();
    }
}
