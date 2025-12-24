package mylibrary.gui.fireworks;

import java.awt.*;
import java.util.ArrayList;

public class Firework {
    private final ArrayList<Particle> particles = new ArrayList<>();

    public Firework(int x, int y) {
        for (int i = 0; i < 50; i++) {
            particles.add(new Particle(x, y));
        }
    }

    public void update() {
        for (Particle p : particles) p.update();
    }

    public void fadeOut() {
        for (Particle p : particles) p.fadeOut();
    }

    public void draw(Graphics g) {
        for (Particle p : particles) p.draw(g);
    }
}
