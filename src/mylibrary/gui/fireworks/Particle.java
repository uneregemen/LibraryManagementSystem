package mylibrary.gui.fireworks;

import java.awt.*;

public class Particle {
    private double x, y;
    private double dx, dy;
    private final Color baseColor;
    private int life = 100;
    private int alpha = 255;

    public Particle(int x, int y) {
        this.x = x;
        this.y = y;

        double angle = Math.random() * 2 * Math.PI;
        double speed = Math.random() * 4 + 1;
        dx = Math.cos(angle) * speed;
        dy = Math.sin(angle) * speed;

        baseColor = new Color(
                (float)Math.random(),
                (float)Math.random(),
                (float)Math.random()
        );
    }

    public void update() {
        x += dx;
        y += dy;
        dy += 0.1;
        life--;
    }

    public void fadeOut() {
        if (alpha > 0) {
            alpha -= 10; // Yavaş yavaş azalt
            if (alpha < 0) alpha = 0;
        }
    }

    public void draw(Graphics g) {
        if (alpha > 0) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setColor(new Color(baseColor.getRed(), baseColor.getGreen(), baseColor.getBlue(), alpha));
            g2d.fillOval((int) x, (int) y, 4, 4);
        }
    }
}
