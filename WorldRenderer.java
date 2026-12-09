import java.awt.*;

public class WorldRenderer {

    public static void drawWorld(Graphics2D g, GamePanel panel) {
        // City background & grid
        g.setColor(new Color(8, 15, 30));
        g.fillRect(0, 0, GamePanel.WIDTH, GamePanel.HEIGHT);

        g.setColor(new Color(16, 30, 56));
        for (int x = 0; x < GamePanel.WIDTH; x += 40) {
            g.drawLine(x, 0, x, GamePanel.HEIGHT);
        }
        for (int y = 0; y < GamePanel.HEIGHT; y += 40) {
            g.drawLine(0, y, GamePanel.WIDTH, y);
        }

        // Cyber City Roads (Horizontal & Vertical)
        g.setColor(new Color(22, 32, 48));
        g.fillRect(0, 225, GamePanel.WIDTH, 60);  // Upper avenue
        g.fillRect(0, 450, GamePanel.WIDTH, 60);  // Lower avenue
        g.fillRect(360, 100, 60, 520);            // Left avenue
        g.fillRect(860, 100, 60, 520);            // Right avenue

        // Neon road lane dividers
        g.setColor(new Color(0, 210, 240, 110));
        for (int x = 15; x < GamePanel.WIDTH; x += 40) {
            g.fillRect(x, 253, 20, 3);
            g.fillRect(x, 478, 20, 3);
        }
        for (int y = 115; y < 610; y += 40) {
            g.fillRect(388, y, 3, 20);
            g.fillRect(888, y, 3, 20);
        }

        // Draw Buildings
        for (BuildingInfo b : panel.buildings) {
            drawBuilding(g, b);
        }

        // Draw Traffic Cars & Road Cones
        drawTrafficAndObstacles(g, panel);

        // Draw Player
        drawPlayer(g, panel.player);
    }

    private static void drawTrafficAndObstacles(Graphics2D g, GamePanel panel) {
        // Car 1 (Upper road)
        int car1Y = 255;
        g.setColor(new Color(0, 0, 0, 90));
        g.fillOval((int) panel.car1X - 23, car1Y + 9, 48, 13);

        g.setColor(new Color(225, 65, 85));
        g.fillRoundRect((int) panel.car1X - 24, car1Y - 15, 48, 25, 8, 8);

        g.setColor(new Color(255, 200, 210));
        g.fillRoundRect((int) panel.car1X - 12, car1Y - 12, 24, 10, 4, 4);

        g.setColor(new Color(22, 25, 34));
        g.fillOval((int) panel.car1X - 16, car1Y + 5, 10, 10);
        g.fillOval((int) panel.car1X + 8, car1Y + 5, 10, 10);

        // Car 2 (Lower road)
        int carY = 480;
        g.setColor(new Color(0, 0, 0, 90));
        g.fillOval((int) panel.car2X - 23, carY + 9, 48, 13);

        g.setColor(new Color(30, 115, 210));
        g.fillRoundRect((int) panel.car2X - 24, carY - 15, 48, 25, 8, 8);

        g.setColor(new Color(140, 220, 255));
        g.fillRoundRect((int) panel.car2X - 12, carY - 12, 24, 10, 4, 4);

        g.setColor(new Color(22, 25, 34));
        g.fillOval((int) panel.car2X - 16, carY + 5, 10, 10);
        g.fillOval((int) panel.car2X + 8, carY + 5, 10, 10);

        // Traffic Cones
        drawCone(g, 520, 255);
        drawCone(g, 560, 255);
    }

    private static void drawCone(Graphics2D g, int x, int y) {
        g.setColor(new Color(255, 130, 20));
        Polygon cone = new Polygon(
                new int[]{x, x - 8, x + 8},
                new int[]{y - 10, y + 8, y + 8}, 3
        );
        g.fillPolygon(cone);
        g.setColor(Color.WHITE);
        g.fillRect(x - 4, y - 2, 8, 3);
    }

    private static void drawBuilding(Graphics2D g, BuildingInfo b) {
        int x = b.x;
        int y = b.y;

        if (b.attacked) {
            g.setColor(new Color(255, 60, 75));
            g.setStroke(new BasicStroke(3));
            g.drawOval(x - 76, y - 74, 152, 136);
        }

        Polygon side = new Polygon(
                new int[]{x + 35, x + 78, x + 78, x + 35},
                new int[]{y - 45, y - 68, y + 10, y + 35}, 4
        );
        Polygon front = new Polygon(
                new int[]{x - 45, x + 35, x + 35, x - 45},
                new int[]{y - 65, y - 45, y + 35, y + 13}, 4
        );
        Polygon roof = new Polygon(
                new int[]{x - 45, x - 8, x + 78, x + 35},
                new int[]{y - 65, y - 91, y - 68, y - 45}, 4
        );

        g.setColor(new Color(6, 13, 30));
        g.fillPolygon(side);

        g.setColor(new Color(16, 36, 65));
        g.fillPolygon(front);

        g.setColor(b.glow.darker());
        g.fillPolygon(roof);

        g.setColor(b.glow);
        g.setStroke(new BasicStroke(2.5f));
        g.drawPolygon(side);
        g.drawPolygon(front);
        g.drawPolygon(roof);

        g.setColor(new Color(38, 190, 220, 180));
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                g.fillRoundRect(x - 35 + col * 23, y - 48 + row * 23, 12, 13, 3, 3);
            }
        }

        g.setColor(new Color(8, 16, 34));
        g.fillRect(x - 9, y - 8, 22, 21);

        g.setColor(new Color(190, 225, 245));
        g.setFont(new Font("Arial", Font.BOLD, 15));
        FontMetrics fm = g.getFontMetrics();
        g.drawString(b.name, x - fm.stringWidth(b.name) / 2, y + 62);

        if (b.attacked) {
            g.setColor(new Color(255, 60, 70));
            g.fillRoundRect(x - 54, y - 119, 108, 25, 8, 8);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 12));
            g.drawString("UNDER ATTACK", x - 46, y - 102);
        }
    }

    private static void drawPlayer(Graphics2D g, Player player) {
        g.setColor(new Color(0, 0, 0, 100));
        g.fillOval((int) player.px - 13, (int) player.py + 10, 27, 10);

        g.setColor(new Color(50, 220, 255));
        g.fillOval((int) player.px - 9, (int) player.py - 20, 18, 18);

        g.setColor(new Color(18, 95, 150));
        g.fillRoundRect((int) player.px - 10, (int) player.py - 4, 20, 22, 8, 8);

        g.setColor(Color.WHITE);
        g.setStroke(new BasicStroke(2));
        g.drawOval((int) player.px - 9, (int) player.py - 20, 18, 18);

        g.setColor(new Color(100, 240, 255));
        g.drawRoundRect((int) player.px - 10, (int) player.py - 4, 20, 22, 8, 8);
    }
}