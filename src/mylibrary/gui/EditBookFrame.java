package mylibrary.gui;

import mylibrary.db.Database;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class EditBookFrame extends JFrame {
    private JTextField titleField, authorIdField, yearField, pagesField, coverField;
    private JComboBox<String> readStatusCombo;
    private JTextField ratingField, releaseDateField;
    private JTextArea aboutField, commentsField;
    private int bookId;

    public EditBookFrame(int bookId) {
        this.bookId = bookId;
        setTitle("Edit Book");
        setSize(500, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0;

        titleField = new JTextField();
        authorIdField = new JTextField();
        yearField = new JTextField();
        pagesField = new JTextField();
        coverField = new JTextField();
        readStatusCombo = new JComboBox<>(new String[]{"Read", "Not Read", "Wish to Read"});
        ratingField = new JTextField();
        releaseDateField = new JTextField();
        aboutField = new JTextArea(3, 20);
        commentsField = new JTextArea(3, 20);

        JScrollPane aboutScroll = new JScrollPane(aboutField);
        JScrollPane commentsScroll = new JScrollPane(commentsField);

        String[] labels = {"Title:", "Author ID:", "Year:", "Pages:", "Cover Path:", "Read Status:", "Rating (0–5):", "Release Date (YYYY-MM-DD):", "About:", "Comments:"};
        Component[] fields = {titleField, authorIdField, yearField, pagesField, coverField, readStatusCombo, ratingField, releaseDateField, aboutScroll, commentsScroll};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0;
            gbc.weightx = 0.3;
            panel.add(new JLabel(labels[i]), gbc);
            gbc.gridx = 1;
            gbc.weightx = 0.7;
            panel.add(fields[i], gbc);
            gbc.gridy++;
        }

        JButton saveButton = new JButton("💾 Save Changes");
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(saveButton, gbc);

        add(panel);
        setVisible(true);

        readStatusCombo.addActionListener(e -> {
            int status = readStatusCombo.getSelectedIndex() + 1;
            boolean isRead = (status == 1);
            ratingField.setEnabled(isRead);
            commentsField.setEnabled(isRead);
        });

        saveButton.addActionListener(e -> updateBook());

        loadBookDetails();
    }

    private void loadBookDetails() {
        try (Connection conn = Database.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(
                "SELECT title, authorId, year, numberOfPages, cover, about, readStatus, rating, comments, releaseDate FROM books WHERE bookId = ?");
            stmt.setInt(1, bookId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                titleField.setText(rs.getString("title"));
                authorIdField.setText(String.valueOf(rs.getInt("authorId")));
                yearField.setText(String.valueOf(rs.getInt("year")));
                pagesField.setText(String.valueOf(rs.getInt("numberOfPages")));
                coverField.setText(rs.getString("cover"));
                aboutField.setText(rs.getString("about"));
                readStatusCombo.setSelectedIndex(rs.getInt("readStatus") - 1);
                ratingField.setText(String.valueOf(rs.getInt("rating")));
                commentsField.setText(rs.getString("comments"));
                Date releaseDate = rs.getDate("releaseDate");
                releaseDateField.setText(releaseDate != null ? releaseDate.toString() : "");

                boolean isRead = rs.getInt("readStatus") == 1;
                ratingField.setEnabled(isRead);
                commentsField.setEnabled(isRead);
            } else {
                JOptionPane.showMessageDialog(this, "Book not found.");
                dispose();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void updateBook() {
        try (Connection conn = Database.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(
                "UPDATE books SET title=?, authorId=?, year=?, numberOfPages=?, cover=?, about=?, readStatus=?, rating=?, comments=?, releaseDate=? WHERE bookId=?");

            stmt.setString(1, titleField.getText().trim());
            stmt.setInt(2, Integer.parseInt(authorIdField.getText().trim()));
            stmt.setInt(3, Integer.parseInt(yearField.getText().trim()));
            stmt.setInt(4, Integer.parseInt(pagesField.getText().trim()));
            stmt.setString(5, coverField.getText().trim());
            stmt.setString(6, aboutField.getText().trim());
            stmt.setInt(7, readStatusCombo.getSelectedIndex() + 1);
            stmt.setInt(8, Integer.parseInt(ratingField.getText().trim()));
            stmt.setString(9, commentsField.getText().trim());
            String releaseDate = releaseDateField.getText().trim();
            if (releaseDate.isEmpty()) {
                stmt.setNull(10, Types.DATE);
            } else {
                stmt.setDate(10, Date.valueOf(releaseDate));
            }
            stmt.setInt(11, bookId);

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Book updated successfully.");
            dispose();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
