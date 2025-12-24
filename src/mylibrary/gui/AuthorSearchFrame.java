package mylibrary.gui;

import mylibrary.db.Database;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class AuthorSearchFrame extends JFrame {
    public AuthorSearchFrame() {
        setTitle("Search Author");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

       
        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField(10);

        JLabel surnameLabel = new JLabel("Surname:");
        JTextField surnameField = new JTextField(10);

        JLabel idLabel = new JLabel("Author ID:");
        JTextField idField = new JTextField(5);

        JButton searchButton = new JButton("Search");

        
        String[] columns = {"Author ID", "Name", "Surname"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        
        searchButton.addActionListener(e -> {
            model.setRowCount(0);
            String name = nameField.getText().trim();
            String surname = surnameField.getText().trim();
            String authorIdText = idField.getText().trim();
            Integer authorId = null;

            if (!authorIdText.isEmpty()) {
                try {
                    authorId = Integer.parseInt(authorIdText);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Author ID must be a number.");
                    return;
                }
            }

            if (name.isEmpty() && surname.isEmpty() && authorId == null) {
                JOptionPane.showMessageDialog(this, "Please enter at least one field.");
                return;
            }

            try (Connection conn = Database.getConnection();
                 CallableStatement stmt = conn.prepareCall("{CALL searchAuthorAdvanced(?, ?, ?)}")) {

                stmt.setString(1, name);
                stmt.setString(2, surname);
                if (authorId != null)
                    stmt.setInt(3, authorId);
                else
                    stmt.setNull(3, java.sql.Types.INTEGER);

                ResultSet rs = stmt.executeQuery();

                boolean found = false;
                while (rs.next()) {
                    found = true;
                    Object[] row = {
                            rs.getInt("authorId"),
                            rs.getString("name"),
                            rs.getString("surname")
                    };
                    model.addRow(row);
                }

                if (!found) {
                    JOptionPane.showMessageDialog(this, "No matching authors found.");
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
            }
        });

       
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        inputPanel.setPreferredSize(new Dimension(700, 60));

        inputPanel.add(nameLabel);
        inputPanel.add(nameField);
        inputPanel.add(surnameLabel);
        inputPanel.add(surnameField);
        inputPanel.add(idLabel);
        inputPanel.add(idField);
        inputPanel.add(searchButton);

        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        setVisible(true);
    }
}
