package mylibrary.gui;

import mylibrary.db.Database;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class CurrentlyReadingBooksFrame extends JFrame {
    public CurrentlyReadingBooksFrame() {
        setTitle("Currently Reading Books");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] columns = {"Book ID", "Title", "Author ID", "Year", "Pages", "Rating", "Comments"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        try (Connection conn = Database.getConnection();
             CallableStatement stmt = conn.prepareCall("{CALL getCurrentlyReadingBooks()}");
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Object[] row = {
                        rs.getInt("bookId"),
                        rs.getString("title"),
                        rs.getInt("authorId"),
                        rs.getInt("year"),
                        rs.getInt("numberOfPages"),
                        rs.getInt("rating"),
                        rs.getString("comments")
                };
                model.addRow(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        }

        add(new JScrollPane(table), BorderLayout.CENTER);
        setVisible(true);
    }
}
