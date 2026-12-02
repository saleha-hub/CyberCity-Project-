import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

public class LoginPanel extends JPanel {
    private static final Color BTN_BG = new Color(85, 0, 180);
    private static final Color BTN_HOVER = new Color(115, 20, 220);
    private static final Color BOX_BG = new Color(8, 18, 42, 190);

    JFrame frame;
    JTextField username = new JTextField("Enter username");
    BufferedImage background;

    public LoginPanel(JFrame frame) {
        this.frame = frame;
        setLayout(null);
        loadBackground();

        username.setFont(new Font("Arial", Font.PLAIN, 24));
        username.setOpaque(false);
        username.setForeground(Color.WHITE);
        username.setCaretColor(Color.CYAN);
        username.setHorizontalAlignment(JTextField.CENTER);
        username.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        username.addActionListener(e -> startGame());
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
        add(username);

        JButton play = new JButton("PLAY");
        play.setFont(new Font("Arial", Font.BOLD, 25));
        play.setForeground(Color.WHITE);
        play.setBackground(BTN_BG);
        play.setFocusPainted(false);
        play.setCursor(new Cursor(Cursor.HAND_CURSOR));
        play.setBorder(BorderFactory.createLineBorder(Color.CYAN, 3));
        play.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                play.setBackground(BTN_HOVER);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                play.setBackground(BTN_BG);
            }
        });
        add(play);

        play.addActionListener(e -> startGame());
    }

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

    private void startGame() {
        String name = username.getText().trim();
        if (name.isEmpty() || name.equals("Enter username")) {
            name = "Player";
        }
        if (name.length() > 16) {
            name = name.substring(0, 16);
        }
        frame.setContentPane(new GamePanel(frame, name));
        frame.revalidate();
        frame.repaint();
    }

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
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (background != null) {
            g2.drawImage(background, 0, 0, getWidth(), getHeight(), null);
        } else {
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

        int w = getWidth();
        int h = getHeight();
        g2.setColor(BOX_BG);
        g2.fillRoundRect(w / 2 - 195, h / 2 + 28, 390, 60, 12, 12);
        g2.setColor(Color.CYAN);
        g2.drawRoundRect(w / 2 - 195, h / 2 + 28, 390, 60, 12, 12);

        g2.dispose();
    }
    private static final String PLACEHOLDER = "Enter username";
    JButton play = new JButton("PLAY");
    private void setupUsernameField() {
        username.setFont(new Font("Arial", Font.PLAIN, 24));
        username.setOpaque(false);
        username.setForeground(Color.WHITE);
        username.setCaretColor(Color.CYAN);
        username.setHorizontalAlignment(JTextField.CENTER);
        username.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        username.addActionListener(e -> startGame());
        username.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                if (username.getText().equals(PLACEHOLDER)) {
                    username.setText("");
                }
            }

            public void focusLost(java.awt.event.FocusEvent e) {
                if (username.getText().trim().isEmpty()) {
                    username.setText(PLACEHOLDER);
                }
            }
        });
        add(username);
    }
}