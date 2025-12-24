package mylibrary.gui;

import mylibrary.db.Database;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ReadFilterFrame extends JFrame {
    public ReadFilterFrame() {
        setTitle("Top Rated & Read Books");
        setSize(900, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        String[] columns = {"ID", "Title", "Author ID", "Year", "Pages", "Read", "Rating", "Comments"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        try (Connection conn = Database.getConnection();
             CallableStatement stmt = conn.prepareCall("{CALL getTopReadBooks()}");
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Object[] row = {
                        rs.getInt("bookId"),
                        rs.getString("title"),
                        rs.getInt("authorId"),
                        rs.getInt("year"),
                        rs.getInt("numberOfPages"),
                        rs.getInt("readStatus"),
                        rs.getInt("rating"),
                        rs.getString("comments")
                };
                model.addRow(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
        }

        add(new JScrollPane(table), BorderLayout.CENTER);
        setVisible(true);
    }
}
