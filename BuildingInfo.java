import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

// Data model representing an interactive building in Cyber City
public class BuildingInfo {
    public static final int DEFAULT_DOOR_WIDTH = 28;
    public static final int DEFAULT_DOOR_HEIGHT = 22;
    public static final int DEFAULT_INTERACTION_PADDING = 18;

    private String name;
    private String category;
    private String description;
    private Rectangle bounds;
    private Color accentColor;
    private int rewardPoints;
    private boolean visited = false;
    private boolean unlocked = true;
    private int energyCost = 10;
    private int requiredScoreToUnlock = 0;

    public BuildingInfo(String name, String category, String description, Rectangle bounds, Color accentColor, int rewardPoints) {
        this.name = name;
        this.category = category;
        this.description = description;
        this.bounds = bounds;
        this.accentColor = accentColor != null ? accentColor : Color.CYAN;
        this.rewardPoints = Math.max(0, rewardPoints);
    }

    public static List<BuildingInfo> createDefaultCityBuildings() {
        List<BuildingInfo> list = new ArrayList<>();
        list.add(new BuildingInfo("Cyber Lab", "Research", "AI neural core and quantum encryption research hub.", new Rectangle(90, 90, 190, 110), Color.CYAN, 150));
        list.add(new BuildingInfo("Plasma Grid", "Power", "High-voltage fusion substation recharging agent suits.", new Rectangle(920, 90, 190, 110), Color.ORANGE, 100));
        list.add(new BuildingInfo("Neon MedBay", "Medical", "Automated cybernetic trauma and bio-repair clinic.", new Rectangle(90, 480, 190, 110), Color.GREEN, 120));
        list.add(new BuildingInfo("Data Vault", "Finance", "Encrypted crypto-ledger and high-security server bank.", new Rectangle(920, 480, 190, 110), Color.MAGENTA, 200));
        BuildingInfo citadel = new BuildingInfo("Nexus Citadel", "Command", "Central mainframe tower governing Cyber City.", new Rectangle(500, 70, 200, 115), new Color(255, 70, 130), 500);
        citadel.setRequiredScoreToUnlock(450);
        list.add(citadel);
        return list;
    }

    public static int countVisited(List<BuildingInfo> buildings) {
        if (buildings == null) return 0;
        int count = 0;
        for (BuildingInfo b : buildings) {
            if (b != null && b.isVisited()) count++;
        }
        return count;
    }

    public static boolean areAllVisited(List<BuildingInfo> buildings) {
        return buildings != null && !buildings.isEmpty() && countVisited(buildings) == buildings.size();
    }

    public static int unlockEligibleBuildings(List<BuildingInfo> buildings, int score) {
        if (buildings == null) return 0;
        int newlyUnlocked = 0;
        for (BuildingInfo b : buildings) {
            if (b != null && b.tryUnlock(score)) newlyUnlocked++;
        }
        return newlyUnlocked;
    }

    public static void resetAll(List<BuildingInfo> buildings) {
        if (buildings == null) return;
        for (BuildingInfo b : buildings) {
            if (b != null) b.reset();
        }
    }

    public static boolean collidesWithAny(List<BuildingInfo> buildings, Rectangle entityBounds) {
        if (buildings == null || entityBounds == null) return false;
        for (BuildingInfo b : buildings) {
            if (b != null && b.getBounds().intersects(entityBounds)) return true;
        }
        return false;
    }

    public static int getTotalAvailablePoints(List<BuildingInfo> buildings) {
        if (buildings == null) return 0;
        int total = 0;
        for (BuildingInfo b : buildings) {
            if (b != null) total += b.getRewardPoints();
        }
        return total;
    }

    public static BuildingInfo findNearestBuilding(List<BuildingInfo> buildings, Player player) {
        if (buildings == null || player == null) return null;
        for (BuildingInfo b : buildings) {
            if (b != null && b.isPlayerInRange(player)) return b;
        }
        return null;
    }

    public boolean tryUnlock(int currentScore) {
        if (!unlocked && currentScore >= requiredScoreToUnlock) {
            unlocked = true;
            return true;
        }
        return false;
    }

    public String interact(Player player) {
        if (player == null) return "Invalid agent.";
        if (!unlocked && !tryUnlock(player.getScore())) {
            return name + " locked! Requires " + requiredScoreToUnlock + " pts.";
        }
        if ("Power".equalsIgnoreCase(category)) {
            visited = true;
            player.rechargeEnergy(40);
            return name + ": Recharged +40 Energy!";
        }
        if (!visited) {
            if (!player.useEnergy(energyCost)) {
                return "Not enough energy (" + energyCost + " required) to access " + name;
            }
            visited = true;
            player.addScore(rewardPoints);
            if ("Medical".equalsIgnoreCase(category)) {
                player.heal(25);
            }
            return name + " accessed! +" + rewardPoints + " pts";
        }
        if ("Medical".equalsIgnoreCase(category)) {
            player.heal(25);
            return name + ": Bio-nanites restored +25 HP!";
        }
        return description;
    }

    public boolean isPlayerInRange(Player player) {
        return player != null && player.getBounds().intersects(getInteractionZone());
    }

    public Rectangle getDoorBounds() {
        return new Rectangle(bounds.x + (bounds.width - DEFAULT_DOOR_WIDTH) / 2, bounds.y + bounds.height - DEFAULT_DOOR_HEIGHT, DEFAULT_DOOR_WIDTH, DEFAULT_DOOR_HEIGHT);
    }

    public Rectangle getInteractionZone() {
        return getInteractionZone(DEFAULT_INTERACTION_PADDING);
    }

    public Rectangle getInteractionZone(int padding) {
        return new Rectangle(bounds.x - padding, bounds.y - padding, bounds.width + padding * 2, bounds.height + padding * 2);
    }

    public void draw(Graphics2D g2, boolean highlighted) {
        g2.setColor(new Color(22, 28, 48));
        g2.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
        g2.setColor(accentColor);
        g2.fillRect(bounds.x, bounds.y, bounds.width, 8);
        g2.fillRect(bounds.x + bounds.width - 18, bounds.y - 12, 3, 12);
        g2.setColor(unlocked ? Color.GREEN : Color.RED);
        g2.fillOval(bounds.x + bounds.width - 19, bounds.y - 16, 5, 5);
        g2.setColor(highlighted ? Color.WHITE : accentColor);
        g2.drawRect(bounds.x, bounds.y, bounds.width, bounds.height);
        g2.setFont(new Font("Arial", Font.BOLD, 13));
        g2.setColor(Color.WHITE);
        g2.drawString(name, bounds.x + 10, bounds.y + 26);
        g2.setFont(new Font("Arial", Font.PLAIN, 11));
        g2.setColor(accentColor);
        g2.drawString("[" + category + "]", bounds.x + 10, bounds.y + 42);
        g2.setColor(new Color(accentColor.getRed(), accentColor.getGreen(), accentColor.getBlue(), 70));
        for (int wx = bounds.x + 14; wx < bounds.x + bounds.width - 20; wx += 26) {
            g2.fillRect(wx, bounds.y + 52, 14, 10);
        }
        Rectangle door = getDoorBounds();
        g2.setColor(new Color(10, 14, 26));
        g2.fillRect(door.x, door.y, door.width, door.height);
        g2.setColor(accentColor);
        g2.drawRect(door.x, door.y, door.width, door.height);
        if (!unlocked) {
            g2.setColor(Color.RED);
            g2.drawString("LOCKED (" + requiredScoreToUnlock + "pt)", bounds.x + bounds.width - 88, bounds.y + 24);
        } else if (visited) {
            g2.setColor(Color.GREEN);
            g2.drawString("DONE", bounds.x + bounds.width - 38, bounds.y + 24);
        }
        if (highlighted) {
            Rectangle zone = getInteractionZone();
            g2.setColor(new Color(255, 255, 0, 75));
            g2.drawRect(zone.x, zone.y, zone.width, zone.height);
            g2.setColor(Color.YELLOW);
            g2.drawString("[E] Interact", bounds.x + 10, bounds.y - 6);
        }
    }

    public String getSummaryLine() {
        String state = !unlocked ? "LOCKED (" + requiredScoreToUnlock + " pts)" : (visited ? "COMPLETED" : "ACTIVE (+" + rewardPoints + " pts)");
        return name + " [" + category + "] - " + state;
    }

    public void reset() {
        this.visited = false;
        if (requiredScoreToUnlock > 0) {
            this.unlocked = false;
        }
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public Rectangle getBounds() { return bounds; }
    public int getCenterX() { return bounds.x + bounds.width / 2; }
    public int getCenterY() { return bounds.y + bounds.height / 2; }
    public Color getAccentColor() { return accentColor; }
    public int getRewardPoints() { return rewardPoints; }
    public boolean isVisited() { return visited; }
    public void setVisited(boolean visited) { this.visited = visited; }
    public boolean isUnlocked() { return unlocked; }
    public void setUnlocked(boolean unlocked) { this.unlocked = unlocked; }
    public int getEnergyCost() { return energyCost; }
    public void setEnergyCost(int energyCost) { this.energyCost = Math.max(0, energyCost); }
    public int getRequiredScoreToUnlock() { return requiredScoreToUnlock; }
    public void setRequiredScoreToUnlock(int requiredScoreToUnlock) {
        this.requiredScoreToUnlock = Math.max(0, requiredScoreToUnlock);
        if (this.requiredScoreToUnlock > 0) {
            this.unlocked = false;
        }
    }

    @Override
    public String toString() {
        return "BuildingInfo{name='" + name + "', category='" + category + "', visited=" + visited + ", unlocked=" + unlocked + "}";
    }
}