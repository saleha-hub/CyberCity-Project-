import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.io.File;

// Represents the Cyber Agent controlled by the user in Cyber City
public class Player {
    public static final int DEFAULT_WIDTH = 48;
    public static final int DEFAULT_HEIGHT = 48;
    public static final int DEFAULT_SPEED = 5;
    public static final int MAX_ENERGY = 100;
    public static final int SHIELD_COST = 20;

    private String name;
    private int x = 600;
    private int y = 340;
    private int width = DEFAULT_WIDTH;
    private int height = DEFAULT_HEIGHT;
    private int speed = DEFAULT_SPEED;
    private int health = 100;
    private int maxHealth = 100;
    private int energy = MAX_ENERGY;
    private int score = 0;
    private boolean shieldActive = false;
    private String direction = "DOWN";
    private Image sprite;

    public Player(String name, int startX, int startY) {
        this.name = name;
        this.x = startX;
        this.y = startY;
        loadSprite();
    }

    private void loadSprite() {
        File file = new File("assets/player.png");
        if (!file.exists()) {
            file = new File("CyberCity/assets/player.png");
        }
        if (file.exists()) {
            sprite = new ImageIcon(file.getAbsolutePath()).getImage();
        }
    }

    public void moveUp() {
        y = Math.max(0, y - speed);
        direction = "UP";
    }

    public void moveDown(int panelHeight) {
        y = Math.max(0, Math.min(panelHeight - height, y + speed));
        direction = "DOWN";
    }

    public void moveLeft() {
        x = Math.max(0, x - speed);
        direction = "LEFT";
    }

    public void moveRight(int panelWidth) {
        x = Math.max(0, Math.min(panelWidth - width, x + speed));
        direction = "RIGHT";
    }

    public void takeDamage(int amount) {
        if (amount <= 0) return;
        int actualDamage = shieldActive ? amount / 2 : amount;
        health = Math.max(0, health - actualDamage);
        if (health == 0) {
            deactivateShield();
        }
    }

    public void heal(int amount) {
        if (amount > 0) {
            health = Math.min(maxHealth, health + amount);
        }
    }

    public boolean useEnergy(int cost) {
        if (energy >= cost) {
            energy -= cost;
            return true;
        }
        return false;
    }

    public void rechargeEnergy(int amount) {
        if (amount > 0) {
            energy = Math.min(MAX_ENERGY, energy + amount);
        }
    }

    public void addScore(int points) {
        if (points > 0) {
            score += points;
        }
    }

    public void toggleShield() {
        if (!shieldActive && useEnergy(SHIELD_COST)) {
            shieldActive = true;
        } else {
            shieldActive = false;
        }
    }

    public void deactivateShield() {
        this.shieldActive = false;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public boolean isAlive() {
        return health > 0;
    }

    public double distanceTo(int targetX, int targetY) {
        return Math.hypot(getCenterX() - targetX, getCenterY() - targetY);
    }

    public boolean isNear(Rectangle area, int range) {
        if (area == null) return false;
        Rectangle expanded = new Rectangle(area.x - range, area.y - range, area.width + range * 2, area.height + range * 2);
        return getBounds().intersects(expanded);
    }

    public boolean collidesWith(Rectangle obstacle) {
        return obstacle != null && getBounds().intersects(obstacle);
    }

    private void drawFallbackAvatar(Graphics2D g2) {
        g2.setColor(Color.CYAN);
        g2.fillRoundRect(x, y, width, height, 10, 10);
        g2.setColor(new Color(15, 25, 60));
        int visorX = direction.equals("LEFT") ? x + 4 : (direction.equals("RIGHT") ? x + 12 : x + 8);
        int visorY = direction.equals("UP") ? y + 6 : y + 12;
        g2.fillRect(visorX, visorY, width - 16, 10);
        g2.setColor(Color.WHITE);
        g2.drawRoundRect(x, y, width, height, 10, 10);
    }

    public void draw(Graphics2D g2) {
        if (sprite != null) {
            g2.drawImage(sprite, x, y, width, height, null);
        } else {
            drawFallbackAvatar(g2);
        }
        if (shieldActive) {
            g2.setColor(new Color(0, 200, 255, 50));
            g2.fillOval(x - 6, y - 6, width + 12, height + 12);
            g2.setColor(new Color(0, 220, 255, 180));
            g2.drawOval(x - 6, y - 6, width + 12, height + 12);
        }
        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(x, y - 5, width, 4);
        int hpWidth = (int) ((health / (double) maxHealth) * width);
        g2.setColor(health > 30 ? Color.GREEN : Color.RED);
        g2.fillRect(x, y - 5, hpWidth, 4);
        g2.setFont(new Font("Arial", Font.BOLD, 12));
        g2.setColor(Color.WHITE);
        g2.drawString(name != null ? name : "Player", x, y - 10);
    }

    public String getName() { return name; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getCenterX() { return x + width / 2; }
    public int getCenterY() { return y + height / 2; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getEnergy() { return energy; }
    public int getScore() { return score; }
    public boolean isShieldActive() { return shieldActive; }
    public String getDirection() { return direction; }
    public int getSpeed() { return speed; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setSpeed(int speed) {
        if (speed > 0) {
            this.speed = speed;
        }
    }

    public void reset(int startX, int startY) {
        this.x = startX;
        this.y = startY;
        this.speed = DEFAULT_SPEED;
        this.health = maxHealth;
        this.energy = MAX_ENERGY;
        this.score = 0;
        this.shieldActive = false;
        this.direction = "DOWN";
    }

    @Override
    public String toString() {
        return "Player{name='" + name + "', hp=" + health + ", energy=" + energy + ", dir=" + direction + ", score=" + score + "}";
    }
    private void drawHealthBar(Graphics2D g2) {
        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(x, y - 5, width, 4);
        int hpWidth = (int) ((health / (double) maxHealth) * width);
        g2.setColor(health > 30 ? Color.GREEN : Color.RED);
        g2.fillRect(x, y - 5, hpWidth, 4);
        Color barColor = health > 60 ? Color.GREEN : (health > 30 ? Color.YELLOW : Color.RED);
        g2.setColor(barColor);
    }
    private void drawShieldAura(Graphics2D g2) {
        if (!shieldActive) return;
        g2.setColor(new Color(0, 200, 255, 50));
        g2.fillOval(x - 6, y - 6, width + 12, height + 12);
        g2.setColor(new Color(0, 220, 255, 180));
        g2.drawOval(x - 6, y - 6, width + 12, height + 12);
        g2.drawOval(x - 3, y - 3, width + 6, height + 6);
    }
    private void drawNameTag(Graphics2D g2) {
        String label = name != null ? name : "Player";
        g2.setFont(new Font("Arial", Font.BOLD, 12));
        g2.setColor(Color.BLACK);
        g2.drawString(label, x + 1, y - 9);
        g2.setColor(Color.WHITE);
        g2.drawString(label, x, y - 10);
    }
    public static final int MAX_HEALTH = 100;
    public void setMaxHealth(int maxHealth) {
        if (maxHealth > 0) {
            this.maxHealth = maxHealth;
            this.health = Math.min(this.health, maxHealth);
        }
    }
    public double getHealthPercentage() {
        return health / (double) maxHealth;
    }
    public double getEnergyPercentage() {
        return energy / (double) MAX_ENERGY;
    }
    public boolean hasLowHealth() {
        return health <= 30;
    }
    public boolean canActivateShield() {
        return !shieldActive && energy >= SHIELD_COST;
    }
    public void moveBy(int dx, int dy, int panelWidth, int panelHeight) {
        x = Math.max(0, Math.min(panelWidth - width, x + dx));
        y = Math.max(0, Math.min(panelHeight - height, y + dy));
        if (Math.abs(dx) >= Math.abs(dy) && dx != 0) {
            direction = dx > 0 ? "RIGHT" : "LEFT";
        } else if (dy != 0) {
            direction = dy > 0 ? "DOWN" : "UP";
        }
        
    }
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
    }
    public Player(String name) {
        this(name, 600, 340);
    }
}