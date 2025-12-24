package mylibrary.gui;

import mylibrary.db.Database;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;

public class BookSearchFrame extends JFrame {
    public BookSearchFrame() {
        setTitle("Search Book by ID or Name");
        setSize(550, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel idLabel = new JLabel("Book ID:");
        JTextField idField = new JTextField(5);
        JLabel nameLabel = new JLabel("Book Name:");
        JTextField nameField = new JTextField(15);
        JButton searchButton = new JButton("Search");

        JTextArea resultArea = new JTextArea(15, 45);
        resultArea.setEditable(false);

        JPanel inputPanel = new JPanel();
        inputPanel.add(idLabel);
        inputPanel.add(idField);
        inputPanel.add(nameLabel);
        inputPanel.add(nameField);
        inputPanel.add(searchButton);

        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        searchButton.addActionListener((ActionEvent e) -> {
            String idInput = idField.getText().trim();
            String nameInput = nameField.getText().trim();

            if (idInput.isEmpty() && nameInput.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a Book ID or Name.");
                return;
            }

            StringBuilder query = new StringBuilder("SELECT * FROM books WHERE 1=1");
            boolean hasId = false, hasName = false;

            if (!idInput.isEmpty()) {
                query.append(" AND bookId = ?");
                hasId = true;
            }
            if (!nameInput.isEmpty()) {
                query.append(" AND title LIKE ?");
                hasName = true;
            }

            try (Connection conn = Database.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query.toString())) {

                int paramIndex = 1;
                if (hasId) {
                    try {
                        stmt.setInt(paramIndex++, Integer.parseInt(idInput));
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(this, "Book ID must be a number.");
                        return;
                    }
                }
                if (hasName) {
                    stmt.setString(paramIndex, "%" + nameInput + "%");
                }

                ResultSet rs = stmt.executeQuery();
                StringBuilder results = new StringBuilder();

                while (rs.next()) {
                    String result = "Title: " + rs.getString("title") +
                            "\nAuthor ID: " + rs.getInt("authorId") +
                            "\nYear: " + rs.getInt("year") +
                            "\nPages: " + rs.getInt("numberOfPages") +
                            "\nRead Status: " + rs.getInt("readStatus") +
                            "\nRating: " + rs.getInt("rating") +
                            "\nCover: " + rs.getString("cover") +
                            "\nAbout: " + rs.getString("about") +
                            "\nComments: " + rs.getString("comments") +
                            "\nRelease Date: " + rs.getDate("releaseDate");
                            
                    results.append(result);
                }

                if (results.length() > 0) {
                    resultArea.setText(results.toString());
                } else {
                    resultArea.setText("No books found.");
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
            }
        });

        setVisible(true);
    }
}
