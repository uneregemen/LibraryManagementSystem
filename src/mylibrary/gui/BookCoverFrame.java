package mylibrary.gui;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class BookCoverFrame extends JFrame {
    public BookCoverFrame(String coverFileName) {
        setTitle("Book Cover");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        String fixedPath = coverFileName.startsWith("images/") ? coverFileName : "images/" + coverFileName;

        try {
            File file = new File(fixedPath);
            if (!file.exists()) {
                throw new IOException("Cover image not found: \n" + file.getAbsolutePath());
            }

            BufferedImage image = ImageIO.read(file);
            Image scaledImage = image.getScaledInstance(300, 400, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaledImage));
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Cover image not found:\n" + fixedPath,
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        add(imageLabel);
        setVisible(true);
    }
}
