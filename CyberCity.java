import javax.swing.*;
import java.awt.*;

// Main entry point for Cyber City game
public class CyberCity {

    public static final int WIDTH = 1280;
    public static final int HEIGHT = 720;
    public static final int MIN_WIDTH = 1000;
    public static final int MIN_HEIGHT = 650;
    public static final String TITLE = "Cyber City";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame(TITLE);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(WIDTH, HEIGHT);
            frame.setMinimumSize(new Dimension(MIN_WIDTH, MIN_HEIGHT));
            frame.setLocationRelativeTo(null);
            frame.setResizable(true);
            frame.setContentPane(new LoginPanel(frame));
            frame.setVisible(true);
            frame.toFront();
            System.out.println("Cyber City launched successfully.");
        });
    }
}