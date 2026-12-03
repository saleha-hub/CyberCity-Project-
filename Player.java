import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

// Represents the Cyber Agent controlled by the user in Cyber City
public class Player {
    private String name;
    private int x = 600;
    private int y;
    private int y = 340;
    private int width;
   private int height = 48;
   private int speed = 5;
   private int health = 100;
   private int maxHealth = 100;
   private int energy = 100;
  private int score = 0;
 private boolean shieldActive = false;
 private String direction = "DOWN";
 public Player(String name, int startX, int startY) {
    this.name = name;
    this.x = startX;
    this.y = startY;
    }
    public void moveUp() {
        y -= speed;
        direction = "UP";
    }
    public void moveDown(int panelHeight) {
        if (y + height + speed <= panelHeight) {
            y += speed;
            direction = "DOWN";
        }
        public void moveUp() {
            if (y - speed >= 0) {
            y -= speed;
        }
        direction = "UP";
        }
    }

}