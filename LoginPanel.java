import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

public class LoginPanel extends JPanel {
    JFrame frame;
    JTextField username = new JTextField("Enter username");
    BufferedImage background;

    public LoginPanel(JFrame frame) {
        this.frame = frame;
        setLayout(null);

        try {
            File f = new File("assets/cyber_city_login.png");
            if (!f.exists()) {
                f = new File("CyberCity/assets/cyber_city_login.png");
            }
            if (f.exists()) {
                background = ImageIO.read(f);
            }
        } catch (Exception e) {
            background = null;
        }
        username.setFont(new Font("Arial", Font.PLAIN, 24));
        username.setOpaque(false);
        username.setForeground(Color.WHITE);
        username.setCaretColor(Color.CYAN);
        username.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        add(username);
        JButton play = new JButton("PLAY");
        play.setFont(new Font("Arial", Font.BOLD, 25));
        play.setForeground(Color.WHITE);
        play.setBackground(new Color(85, 0, 180));
        play.setFocusPainted(false);
        play.setBorder(BorderFactory.createLineBorder(Color.CYAN, 3));
        add(play);
        play.addActionListener(e -> {
            String name = username.getText().trim();
            if (name.isEmpty() || name.equals("Enter username")) {
                name = "Player";
            }
            frame.setContentPane(new GamePanel(frame, name));
            frame.revalidate();
            frame.repaint();
        });
    }
}

