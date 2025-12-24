package mylibrary.gui;

import mylibrary.db.Database;
import mylibrary.gui.fireworks.FireworkPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class UserDashboard extends JFrame {
    private String username;

    public UserDashboard(String username) {
        this.username = username;
        setTitle("User Dashboard");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // 🎆 Firework Panel
        FireworkPanel fireworkPanel = new FireworkPanel();
        fireworkPanel.setBounds(0, 0, 500, 500);
        add(fireworkPanel);

        // 🎆 Yazı etiketi
        JLabel fireworksLabel = new JLabel("Welcome User", SwingConstants.CENTER);
        fireworksLabel.setFont(new Font("Arial", Font.BOLD, 22));
        fireworksLabel.setBounds(0, 10, 500, 40);
        fireworksLabel.setForeground(Color.BLUE);
        fireworksLabel.setOpaque(true);
        fireworksLabel.setBackground(new Color(255, 255, 255, 200));
        fireworksLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        add(fireworksLabel);

        // 🚀 Animasyon başlat
        startAnimation(fireworksLabel, fireworkPanel);

        // 📚 Dashboard butonları
        int startX = 125;
        int startY = 70;
        int buttonWidth = 250;
        int buttonHeight = 30;
        int vGap = 40;

        JButton[] buttons = {
            new JButton("List Books"),
            new JButton("Read & Rated Books"),
            new JButton("Currently Reading"),
            new JButton("Upcoming Releases"),
            new JButton("Search Author"),
            new JButton("Search Book by ID")
        };

        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setBounds(startX, startY + i * vGap, buttonWidth, buttonHeight);
            add(buttons[i]);
        }

        // 🎯 Aksiyonlar
        buttons[0].addActionListener(e -> new BookListFrame(false));
        buttons[1].addActionListener(e -> new ReadFilterFrame());
        buttons[2].addActionListener(e -> new CurrentlyReadingBooksFrame());
        buttons[3].addActionListener(e -> new UpcomingReleasesFrame());
        buttons[4].addActionListener(e -> new AuthorSearchFrame());
        buttons[5].addActionListener(e -> new BookSearchFrame());

        setVisible(true);
    }

    private void startAnimation(JLabel label, FireworkPanel fireworkPanel) {
        String[] texts = {
            "Welcome User",
            "You're In!",
            "Happy Exploring",
            "Enjoy Reading"
        };

        Color[] colors = {
            Color.RED, Color.MAGENTA, Color.ORANGE, Color.BLUE
        };

        Timer animationTimer = new Timer(1000, null);
        animationTimer.addActionListener(new AbstractAction() {
            int index = 0;

            @Override
            public void actionPerformed(ActionEvent e) {
                if (index < texts.length) {
                    label.setText(texts[index]);
                    label.setForeground(colors[index % colors.length]);
                    index++;
                } else {
                    label.setText("Enjoy Reading");
                    label.setForeground(Color.GREEN.darker());
                    fireworkPanel.setVisible(false);
                    animationTimer.stop();
                }
            }
        });
        animationTimer.start();
    }
}
