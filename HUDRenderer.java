import java.awt.*;

public class HUDRenderer {
    public static void drawHUD(Graphics2D g, GamePanel panel) {
        panel.optionRects.clear();
        // Top information panel
        g.setColor(new Color(4, 10, 25, 235));
        g.fillRoundRect(18, 15, 1244, 83, 18, 18);
   
