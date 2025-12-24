package mylibrary.gui;

import mylibrary.db.Database;
import mylibrary.gui.fireworks.FireworkPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;

public class AdminDashboard extends JFrame {

    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // 🎆 Firework paneli
        FireworkPanel fireworkPanel = new FireworkPanel();
        fireworkPanel.setBounds(0, 0, 500, 500);
        add(fireworkPanel);

       
        JLabel fireworksLabel = new JLabel("Welcome Admin", SwingConstants.CENTER);
        fireworksLabel.setFont(new Font("Arial", Font.BOLD, 22));
        fireworksLabel.setBounds(0, 10, 500, 40);
        fireworksLabel.setForeground(Color.BLUE);
        fireworksLabel.setOpaque(true);
        fireworksLabel.setBackground(new Color(255, 255, 255, 200));
        fireworksLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        add(fireworksLabel);

        // ✨ Yazı ve renk animasyonu
        String[] texts = {
            "Welcome Admin",
            "Loading System",
            "Access Granted",
            "System Ready"
        };

        Color[] colors = {
            Color.RED, Color.MAGENTA, Color.BLUE, Color.GREEN.darker()
        };

        Timer animationTimer = new Timer(1000, null);
        animationTimer.addActionListener(new AbstractAction() {
            int index = 0;

            @Override
            public void actionPerformed(ActionEvent e) {
                if (index < texts.length) {
                    fireworksLabel.setText(texts[index]);
                    fireworksLabel.setForeground(colors[index]);
                    index++;
                } else {
                    fireworksLabel.setText("System Ready");
                    fireworksLabel.setForeground(Color.CYAN.darker());
                    fireworkPanel.setVisible(false);
                    animationTimer.stop();
                }
            }
        });
        animationTimer.start();

      
        try (Connection conn = Database.getConnection();
             CallableStatement stmt = conn.prepareCall("{CALL getUpcomingReleases()}")) {

            ResultSet rs = stmt.executeQuery();
            StringBuilder sb = new StringBuilder();
            while (rs.next()) {
                String title = rs.getString("title");
                Date date = rs.getDate("releaseDate");
                sb.append("- ").append(title).append(" (Releases on: ").append(date).append(")\n");
            }

            if (sb.length() > 0) {
                JOptionPane.showMessageDialog(this,
                        "Upcoming wishlist releases:\n\n" + sb,
                        "Upcoming Releases",
                        JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        
        int X = 125;
        int Y = 70;
        int buttonWidth = 250;
        int buttonHeight = 30;
        int vGap = 40;

        JButton[] buttons = {
            new JButton("Add Book"),
            new JButton("List Books"),
            new JButton("Search Book by ID"),
            new JButton("Authors With Many Books"),
            new JButton("Read & Rated Books"),
            new JButton("Currently Reading"),
            new JButton("Upcoming Releases"),
            new JButton("Search Author")
        };

        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setBounds(X, Y + i * vGap, buttonWidth, buttonHeight);
            add(buttons[i]);
        }

        // 🎯 Aksiyonlar
        buttons[0].addActionListener(e -> new BookAddFrame());
        buttons[1].addActionListener(e -> new BookListFrame(true));
        buttons[2].addActionListener(e -> new BookSearchFrame());
        buttons[3].addActionListener(e -> new AuthorsWithManyBooksFrame());
        buttons[4].addActionListener(e -> new ReadFilterFrame());
        buttons[5].addActionListener(e -> new CurrentlyReadingBooksFrame());
        buttons[6].addActionListener(e -> new UpcomingReleasesFrame());
        buttons[7].addActionListener(e -> new AuthorSearchFrame());

        setVisible(true);
    }
}
