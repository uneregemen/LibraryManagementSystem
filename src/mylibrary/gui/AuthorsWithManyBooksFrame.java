package mylibrary.gui;

import mylibrary.db.Database;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class AuthorsWithManyBooksFrame extends JFrame {
    public AuthorsWithManyBooksFrame() {
        setTitle("Authors with 3+ Books");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] columns = {"Author ID", "Name", "Surname", "Book Count"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM authorsWithManyBooks")) {

            while (rs.next()) {
                Object[] row = {
                        rs.getInt("authorId"),
                        rs.getString("name"),
                        rs.getString("surname"),
                        rs.getInt("book_count")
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
