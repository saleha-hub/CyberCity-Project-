import java.awt.Color;
import java.awt.Color;
import java.awt.Rectangle;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;
public class BuildingInfo {
    private String name;
    private String category;
    private String description;
    private Rectangle bounds;
    private Color accentColor;
    private int rewardPoints;
    private boolean visited = false;
    private boolean unlocked = true;
    private int energyCost = 10;
    public BuildingInfo(String name, String category, String description, Rectangle bounds, Color accentColor, int rewardPoints) {
        this.name = name;
        this.category = category;
        this.description = description;
        this.bounds = bounds;
        this.accentColor = accentColor;
        this.rewardPoints = rewardPoints;
        this.accentColor = accentColor != null ? accentColor : Color.CYAN;
        this.rewardPoints = Math.max(0, rewardPoints);
    }
    public String getName() {
        return name;
    }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public Rectangle getBounds() { return bounds; }
    public Color getAccentColor() { return accentColor; }
    public int getRewardPoints() { return rewardPoints; }
    public boolean isVisited() { return visited; }
    public void setVisited(boolean visited) { this.visited = visited; }
    public boolean isUnlocked() { return unlocked; }
    public void setUnlocked(boolean unlocked) { this.unlocked = unlocked; }
    public int getEnergyCost() { return energyCost; }
    public void setEnergyCost(int energyCost) { this.energyCost = Math.max(0, energyCost); }
    public void draw(Graphics2D g2, boolean highlighted) {
        g2.setColor(new Color(22, 28, 48));
        g2.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
        g2.setColor(highlighted ? Color.WHITE : accentColor);
        g2.drawRect(bounds.x, bounds.y, bounds.width, bounds.height);
        g2.setColor(accentColor);
        g2.fillRect(bounds.x, bounds.y, bounds.width, 8);
        g2.setColor(Color.WHITE);
        g2.drawString(name, bounds.x + 10, bounds.y + 26);
        g2.setFont(new Font("Arial", Font.BOLD, 13));
        g2.setColor(Color.WHITE);
        g2.drawString(name, bounds.x + 10, bounds.y + 26);
        g2.setFont(new Font("Arial", Font.PLAIN, 11));
        g2.setColor(accentColor);
        g2.drawString("[" + category + "]", bounds.x + 10, bounds.y + 42);
        int doorWidth = 28;
        int doorHeight = 22;
       g2.setColor(accentColor);
        g2.drawRect(bounds.x + (bounds.width - doorWidth) / 2, bounds.y + bounds.height - doorHeight, doorWidth, doorHeight);
        if (visited) {
            g2.setColor(Color.GREEN);
            g2.drawString("✓", bounds.x + bounds.width - 18, bounds.y + 24);
        }
        if (!unlocked) {
            g2.setColor(Color.RED);
            g2.drawString("LOCKED", bounds.x + bounds.width - 50, bounds.y + 24);
        }
        if (highlighted) {
            g2.setColor(Color.YELLOW);
            g2.drawString("[E] Interact", bounds.x + 10, bounds.y - 6);
        }
}
}