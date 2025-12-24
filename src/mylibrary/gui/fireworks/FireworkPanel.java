package mylibrary.gui.fireworks;

import mylibrary.gui.fireworks.Firework;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class FireworkPanel extends JPanel {
    private final ArrayList<Firework> fireworks = new ArrayList<>();
    private final Timer animationTimer;
    private final Timer addFireworkTimer;
    private final Random rand = new Random();

    public FireworkPanel() {
        setOpaque(false);
        setLayout(null);

        // 30 FPS animasyon
        animationTimer = new Timer(33, e -> {
            for (Firework fw : fireworks) fw.update();
            repaint();
        });
        animationTimer.start();

        // Yeni patlamalar ekle
        addFireworkTimer = new Timer(300, e -> addRandomFirework());
        addFireworkTimer.start();

        // 7 saniye sonra animasyonu durdur ve paneli temizle
        Timer stopAllTimer = new Timer(7000, e -> {
            animationTimer.stop();
            addFireworkTimer.stop();
            fireworks.clear();         // Tüm parçacıkları sil
            repaint();                 // Ekranı temizle
            setVisible(false);        // Paneli tamamen görünmez yap
        });
        stopAllTimer.setRepeats(false);
        stopAllTimer.start();
    }

    private void addRandomFirework() {
        int x = rand.nextInt(getWidth());
        int y = rand.nextInt(getHeight() / 2);
        fireworks.add(new Firework(x, y));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Firework fw : fireworks) fw.draw(g);
    }
}
