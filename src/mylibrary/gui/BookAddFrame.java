package mylibrary.gui;

import mylibrary.db.Database;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BookAddFrame extends JFrame {
    public BookAddFrame() {
        setTitle("Add Book");
        setSize(500, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0;

        JTextField titleField = new JTextField();
        JTextField authorNameField = new JTextField();
        JTextField authorSurnameField = new JTextField();
        JTextField yearField = new JTextField();
        JTextField pagesField = new JTextField();
        JTextField coverField = new JTextField();
        JComboBox<String> readStatusCombo = new JComboBox<>(new String[]{"Read", "Not Read", "Wish to Read"});
        JTextField ratingField = new JTextField();
        JTextField releaseDateField = new JTextField();
        JTextArea aboutField = new JTextArea(3, 20);
        JTextArea commentsField = new JTextArea(3, 20);

        JScrollPane aboutScroll = new JScrollPane(aboutField);
        JScrollPane commentsScroll = new JScrollPane(commentsField);

        String[] labels = {"Title:", "Author Name:", "Author Surname:", "Year:", "Pages:", "Cover Path (Book1.jpg):", "Read Status:", "Rating (0–5):", "Release Date (YYYY-MM-DD):", "About:", "Comments:"};
        Component[] fields = {titleField, authorNameField, authorSurnameField, yearField, pagesField, coverField, readStatusCombo, ratingField, releaseDateField, aboutScroll, commentsScroll};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0;
            gbc.weightx = 0.3;
            panel.add(new JLabel(labels[i]), gbc);
            gbc.gridx = 1;
            gbc.weightx = 0.7;
            panel.add(fields[i], gbc);
            gbc.gridy++;
        }

        JButton addButton = new JButton("➕ Add Book");
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(addButton, gbc);

        add(panel);
        setVisible(true);

        readStatusCombo.addActionListener(e -> {
            int status = readStatusCombo.getSelectedIndex() + 1;
            boolean isRead = (status == 1);
            ratingField.setEnabled(isRead);
            commentsField.setEnabled(isRead);
        });

        addButton.addActionListener(e -> {
            String title = titleField.getText().trim();
            String name = authorNameField.getText().trim();
            String surname = authorSurnameField.getText().trim();
            String year = yearField.getText().trim();
            String pages = pagesField.getText().trim();
            String cover = coverField.getText().trim();
            int readStatus = readStatusCombo.getSelectedIndex() + 1;
            String rating = ratingField.getText().trim();
            String releaseDate = releaseDateField.getText().trim();
            String about = aboutField.getText().trim();
            String comments = commentsField.getText().trim();

            try (Connection conn = Database.getConnection()) {
                CallableStatement checkAuthor = conn.prepareCall("{CALL findOrCreateAuthor(?, ?, ?)}");
                checkAuthor.setString(1, name);
                checkAuthor.setString(2, surname);
                checkAuthor.registerOutParameter(3, Types.INTEGER);
                checkAuthor.execute();
                int authorId = checkAuthor.getInt(3);

                CallableStatement addBook = conn.prepareCall("{CALL addBook(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}");
                addBook.setString(1, title);
                addBook.setInt(2, authorId);
                addBook.setInt(3, Integer.parseInt(year));
                addBook.setInt(4, Integer.parseInt(pages));
                addBook.setString(5, cover);
                addBook.setString(6, about);
                addBook.setInt(7, readStatus);
                addBook.setInt(8, Integer.parseInt(rating));
                addBook.setString(9, comments.isEmpty() ? null : comments);
                if (releaseDate.isEmpty()) {
                    addBook.setNull(10, Types.DATE);
                } else {
                    addBook.setDate(10, Date.valueOf(releaseDate));
                }
                addBook.execute();

                JOptionPane.showMessageDialog(this, "Book added successfully.");
                dispose();

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }
}
