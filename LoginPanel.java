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
        @Override
    public void doLayout() {
        int w = getWidth();
        int h = getHeight();
        username.setBounds(w / 2 - 190, h / 2 + 30, 380, 55);
        getComponent(1).setBounds(w / 2 - 125, h / 2 + 115, 250, 65);
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();

        if (background != null) {
            g2.drawImage(background, 0, 0, getWidth(), getHeight(), null);
        }
        else {
            g2.setPaint(new GradientPaint(
                    0, 0, new Color(2, 8, 28),
                    getWidth(), getHeight(), new Color(35, 0, 75)
            ));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.setColor(Color.CYAN);
            g2.setFont(new Font("Arial", Font.BOLD, 65));
            g2.drawString("CYBER CITY", getWidth() / 2 - 220, getHeight() / 2 - 60);
            g2.setFont(new Font("Arial", Font.PLAIN, 20));
            g2.drawString("ENTER THE DIGITAL WORLD", getWidth() / 2 - 145, getHeight() / 2 - 15);
        }
        g2.dispose();
    }
    username.addFocusListener(new java.awt.event.FocusAdapter()) {
            public void focusGained(java.awt.event.FocusEvent e) {
                if (username.getText().equals("Enter username")) {
                    username.setText("");
                }
            }
        }
        username.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                if (username.getText().equals("Enter username")) {
                    username.setText("");
                }
            }

            public void focusLost(java.awt.event.FocusEvent e) {
                if (username.getText().trim().isEmpty()) {
                    username.setText("Enter username");
                }
            }
        });
        private void startGame() {
        String name = username.getText().trim();
        if (name.isEmpty() || name.equals("Enter username")) {
            name = "Player";
        }
        frame.setContentPane(new GamePanel(frame, name));
        frame.revalidate();
        frame.repaint();
    }
    username.addActionListener(e -> startGame());
    play.setCursor(new Cursor(Cursor.HAND_CURSOR));
    play.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                play.setBackground(new Color(115, 20, 220));
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                play.setBackground(new Color(85, 0, 180));
            }
        });
        private void loadBackground() {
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
    }
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    int w = getWidth();
        int h = getHeight();
        g2.setColor(new Color(8, 18, 42, 190));
        g2.fillRoundRect(w / 2 - 195, h / 2 + 28, 390, 60, 12, 12);
        g2.setColor(Color.CYAN);
        g2.drawRoundRect(w / 2 - 195, h / 2 + 28, 390, 60, 12, 12);
    } 
    }


