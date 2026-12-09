import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

public class GamePanel extends JPanel implements ActionListener {

    public static final int WIDTH = 1280;
    public static final int HEIGHT = 720;

    public String playerName = "Agent Nova";
    public int score = 0;
    public String status = "Patrol Cyber City roads and respond to alerts!";
    public boolean gameOver = false;
    public boolean nearAttackedBuilding = false;

    public Player player;
    public List<BuildingInfo> buildings;
    public AttackManager attackManager;
    public Set<Integer> keys = new HashSet<>();
    public List<Rectangle> optionRects = new ArrayList<>();

    // Moving traffic cars & obstacle hit cooldown
    public double car1X = 180;
    public double car2X = 950;
    private double hitCooldown = 0;

    private javax.swing.Timer timer;
    private long lastTime;

    public GamePanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(new Color(8, 15, 30));
        setFocusable(true);

        player = new Player(640, 360);
        buildings = BuildingInfo.createDefaultBuildings();
        attackManager = new AttackManager();

        InputHandler.setupControls(this);
        InputHandler.setupMouse(this);

        lastTime = System.nanoTime();
        timer = new javax.swing.Timer(16, this); // ~60 FPS
        timer.start();
    }

    public GamePanel(String name) {
        this();
        if (name != null && !name.trim().isEmpty()) {
            this.playerName = name.trim();
        }
    }

    public GamePanel(JFrame frame, String name) {
        this(name);
    }

    public void chooseOption(int index) {
        attackManager.chooseOption(index, this);
    }

    public void restart() {
        score = 0;
        gameOver = false;
        nearAttackedBuilding = false;
        status = "System rebooted. Patrol Cyber City!";
        keys.clear();
        optionRects.clear();

        player.reset(640, 360);
        for (BuildingInfo b : buildings) {
            b.attacked = false;
            b.completed = 0;
        }
        attackManager.reset();
        car1X = 180;
        car2X = 950;
        hitCooldown = 0;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        long now = System.nanoTime();
        double dt = (now - lastTime) / 1_000_000_000.0;
        lastTime = now;

        if (!gameOver) {
            update(dt);
        }
        repaint();
    }

    private void update(double dt) {
        if (hitCooldown > 0) {
            hitCooldown -= dt;
        }

        // Player movement
        double speed = 240.0;
        double dx = 0, dy = 0;
        if (keys.contains(KeyEvent.VK_W) || keys.contains(KeyEvent.VK_UP)) dy -= 1;
        if (keys.contains(KeyEvent.VK_S) || keys.contains(KeyEvent.VK_DOWN)) dy += 1;
        if (keys.contains(KeyEvent.VK_A) || keys.contains(KeyEvent.VK_LEFT)) dx -= 1;
        if (keys.contains(KeyEvent.VK_D) || keys.contains(KeyEvent.VK_RIGHT)) dx += 1;

        if (dx != 0 || dy != 0) {
            double len = Math.hypot(dx, dy);
            dx /= len;
            dy /= len;
            player.px = Math.max(40, Math.min(WIDTH - 40, player.px + dx * speed * dt));
            player.py = Math.max(115, Math.min(HEIGHT - 115, player.py + dy * speed * dt));
        }

        // Update traffic cars on horizontal roads
        car1X += 190 * dt;
        if (car1X > WIDTH + 50) car1X = -50;

        car2X -= 220 * dt;
        if (car2X < -50) car2X = WIDTH + 50;

        // Check obstacle collisions (Cars & Cones)
        if (hitCooldown <= 0) {
            Rectangle pRect = new Rectangle((int) player.px - 10, (int) player.py - 12, 20, 26);
            Rectangle c1Rect = new Rectangle((int) car1X - 24, 240, 48, 25);
            Rectangle c2Rect = new Rectangle((int) car2X - 24, 465, 48, 25);
            Rectangle cone1 = new Rectangle(512, 247, 16, 16);
            Rectangle cone2 = new Rectangle(552, 247, 16, 16);

            if (pRect.intersects(c1Rect) || pRect.intersects(c2Rect)
                    || pRect.intersects(cone1) || pRect.intersects(cone2)) {
                player.lives--;
                hitCooldown = 1.5;
                status = "WARNING! Hit road obstacle! Lives left: " + player.lives;
                if (player.lives <= 0) {
                    player.lives = 0;
                    gameOver = true;
                    status = "MISSION FAILED! Out of lives.";
                }
            }
        }

        // Update cyber attack manager
        attackManager.update(dt, this);

        // Check if player reached attacked building
        if (attackManager.activeAttack != null) {
            BuildingInfo target = attackManager.activeAttack;
            double dist = Math.hypot(player.px - target.x, player.py - target.y);
            nearAttackedBuilding = dist <= 115.0;
        } else {
            nearAttackedBuilding = false;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Scale to window size dynamically
        double sx = getWidth() / (double) WIDTH;
        double sy = getHeight() / (double) HEIGHT;
        g2.scale(sx, sy);

        WorldRenderer.drawWorld(g2, this);
        HUDRenderer.drawHUD(g2, this);
    }
}