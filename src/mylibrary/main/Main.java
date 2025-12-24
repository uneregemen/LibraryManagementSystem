package mylibrary.main;

import javax.swing.SwingUtilities;
import mylibrary.gui.LoginFrame;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginFrame();
        });
    }
}
