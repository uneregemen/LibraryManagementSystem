package mylibrary.gui;

import mylibrary.db.Database;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;

public class BookListFrame extends JFrame {
    public BookListFrame(boolean isAdmin) {
        setTitle("Book List");
        setSize(1100, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        String[] columns = {
            "ID", "Title", "Author ID", "Year", "Pages",
            "Read", "Rating", "Cover", "About", "Comments"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "SELECT bookId, title, authorId, year, numberOfPages, readStatus, rating, cover, about, comments FROM books")) {

            while (rs.next()) {
                Object[] row = {
                    rs.getInt("bookId"),
                    rs.getString("title"),
                    rs.getInt("authorId"),
                    rs.getInt("year"),
                    rs.getInt("numberOfPages"),
                    rs.getInt("readStatus"),
                    rs.getInt("rating"),
                    rs.getString("cover"),
                    rs.getString("about"),
                    rs.getString("comments")
                };
                model.addRow(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        }

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        if (isAdmin) {
            JButton deleteButton = new JButton("Delete Book");
            JButton editButton = new JButton("✏ Edit Book");

            deleteButton.addActionListener((ActionEvent e) -> {
                int selectedRow = table.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(this, "Please select a book to delete.");
                    return;
                }

                int bookId = (int) model.getValueAt(selectedRow, 0);
                int authorId = (int) model.getValueAt(selectedRow, 2);

                try (Connection conn = Database.getConnection()) {
                    CallableStatement stmt = conn.prepareCall("{CALL deleteBookWithAuthorCheck(?, ?)}");
                    stmt.setInt(1, bookId);
                    stmt.setInt(2, authorId);
                    stmt.execute();
                    model.removeRow(selectedRow);
                    JOptionPane.showMessageDialog(this, "Book deleted successfully.");
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error deleting book: " + ex.getMessage());
                }
            });

            editButton.addActionListener((ActionEvent e) -> {
                int selectedRow = table.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(this, "Please select a book to edit.");
                    return;
                }
                int bookId = (int) model.getValueAt(selectedRow, 0);
                new EditBookFrame(bookId);
            });

            buttonPanel.add(deleteButton);
            buttonPanel.add(editButton);
        }

        JButton viewCoverButton = new JButton("View Cover");
        viewCoverButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a book to view its cover.");
                return;
            }
            String coverPath = (String) model.getValueAt(selectedRow, 7);
            new BookCoverFrame(coverPath);
        });

        JButton searchByIdButton = new JButton("Search by ID");
        searchByIdButton.addActionListener(e -> new BookSearchFrame());

        buttonPanel.add(viewCoverButton);
        buttonPanel.add(searchByIdButton);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        setVisible(true);
    }
}
