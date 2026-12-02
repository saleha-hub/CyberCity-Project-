import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

public class LoginPanel extends JPanel {
    private static final Color BTN_BG = new Color(85, 0, 180);
    private static final Color BTN_HOVER = new Color(115, 20, 220);
    private static final Color BOX_BG = new Color(8, 18, 42, 190);
    private static final String PLACEHOLDER = "Enter username";

    JFrame frame;
    JTextField username = new JTextField(PLACEHOLDER);
    JButton play = new JButton("PLAY");
    BufferedImage background;

    public LoginPanel(JFrame frame) {
        this.frame = frame;
        setLayout(null);
        loadBackground();
        setupUsernameField();
        setupPlayButton();
    }

    private void setupUsernameField() {
        username.setFont(new Font("Arial", Font.PLAIN, 24));
        username.setOpaque(false);
        username.setForeground(Color.WHITE);
        username.setCaretColor(Color.CYAN);
        username.setHorizontalAlignment(JTextField.CENTER);
        username.setToolTipText("Enter your Cyber Agent codename");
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

    private void setupPlayButton() {
        play.setFont(new Font("Arial", Font.BOLD, 25));
        play.setForeground(Color.WHITE);
        play.setBackground(BTN_BG);
        play.setFocusPainted(false);
        play.setCursor(new Cursor(Cursor.HAND_CURSOR));
        play.setToolTipText("Start defending Cyber City");
        play.setBorder(BorderFactory.createLineBorder(Color.CYAN, 3));
        play.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                play.setBackground(BTN_HOVER);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                play.setBackground(BTN_BG);
            }
        });
        play.addActionListener(e -> startGame());
        add(play);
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

    private String getSanitizedPlayerName() {
        String name = username.getText().trim();
        if (name.isEmpty() || name.equals(PLACEHOLDER)) {
            return "Player";
        }
        return name.length() > 16 ? name.substring(0, 16) : name;
    }

    private void startGame() {
        String name = getSanitizedPlayerName();
        System.out.println("Agent logged in: " + name);
        frame.setContentPane(new GamePanel(frame, name));
        frame.revalidate();
        frame.repaint();
    }

    @Override
    public void doLayout() {
        int w = getWidth();
        int h = getHeight();
        username.setBounds(w / 2 - 190, h / 2 + 30, 380, 55);
        play.setBounds(w / 2 - 125, h / 2 + 115, 250, 65);
    }

    private void drawFallbackScreen(Graphics2D g2) {
        g2.setPaint(new GradientPaint(
                0, 0, new Color(2, 8, 28),
                getWidth(), getHeight(), new Color(35, 0, 75)
        ));
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.setColor(new Color(0, 255, 255, 22));
        for (int x = 0; x < getWidth(); x += 50) g2.drawLine(x, 0, x, getHeight());
        for (int y = 0; y < getHeight(); y += 50) g2.drawLine(0, y, getWidth(), y);
        g2.setColor(Color.CYAN);
        g2.setFont(new Font("Arial", Font.BOLD, 65));
        g2.drawString("CYBER CITY", getWidth() / 2 - 220, getHeight() / 2 - 60);
        g2.setFont(new Font("Arial", Font.PLAIN, 20));
        g2.drawString("ENTER THE DIGITAL WORLD", getWidth() / 2 - 145, getHeight() / 2 - 15);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        if (background != null) {
            g2.drawImage(background, 0, 0, getWidth(), getHeight(), null);
        } else {
            drawFallbackScreen(g2);
        }

        int w = getWidth();
        int h = getHeight();
        g2.setColor(new Color(180, 230, 255));
        g2.setFont(new Font("Arial", Font.BOLD, 13));
        g2.drawString("AGENT CODENAME", w / 2 - 190, h / 2 + 20);

        g2.setColor(BOX_BG);
        g2.fillRoundRect(w / 2 - 195, h / 2 + 28, 390, 60, 12, 12);
        g2.setColor(Color.CYAN);
        g2.setStroke(new BasicStroke(2f));
        g2.drawRoundRect(w / 2 - 195, h / 2 + 28, 390, 60, 12, 12);

        g2.dispose();
    }
    SwingUtilities.invokeLater(() -> play.requestFocusInWindow());
        g2.setColor(new Color(160, 200, 220, 200));
        g2.setFont(new Font("Arial", Font.PLAIN, 13));
        g2.drawString("Press ENTER or click PLAY to begin mission", w / 2 - 135, h - 30);
        private void drawInputFrame(Graphics2D g2) {
        int w = getWidth();
        int h = getHeight();
        g2.setColor(new Color(180, 230, 255));
        g2.setFont(new Font("Arial", Font.BOLD, 13));
        g2.drawString("AGENT CODENAME", w / 2 - 190, h / 2 + 20);

        g2.setColor(BOX_BG);
        g2.fillRoundRect(w / 2 - 195, h / 2 + 28, 390, 60, 12, 12);
        g2.setColor(Color.CYAN);
        g2.setStroke(new BasicStroke(2f));
        g2.drawRoundRect(w / 2 - 195, h / 2 + 28, 390, 60, 12, 12);

        g2.setColor(new Color(160, 200, 220, 200));
        g2.setFont(new Font("Arial", Font.PLAIN, 13));
        g2.drawString("Press ENTER or click PLAY to begin mission", w / 2 - 135, h - 30);
    }
}