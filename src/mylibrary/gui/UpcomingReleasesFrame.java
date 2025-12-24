package mylibrary.gui;

import mylibrary.db.Database;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class UpcomingReleasesFrame extends JFrame {
    public UpcomingReleasesFrame() {
        setTitle("Upcoming Book Releases");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] columns = {"Book ID", "Title", "Author ID", "Release Date"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        try (Connection conn = Database.getConnection();
             CallableStatement stmt = conn.prepareCall("{CALL getUpcomingReleases()}")) {

            ResultSet rs = stmt.executeQuery();
            boolean found = false;
            while (rs.next()) {
                found = true;
                Object[] row = {
                        rs.getInt("bookId"),
                        rs.getString("title"),
                        rs.getInt("authorId"),
                        rs.getDate("releaseDate")
                };
                model.addRow(row);
            }

            if (!found) {
                JOptionPane.showMessageDialog(this, "No upcoming releases within the next 7 days.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        }

        add(new JScrollPane(table), BorderLayout.CENTER);
        setVisible(true);
    }
}
