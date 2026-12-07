import java.awt.*;
import java.awt.geom.Line2D;

public class WorldRenderer {

    public static void drawWorld(Graphics2D g, GamePanel panel) {
        g.setPaint(new GradientPaint(
                0, 0, new Color(11, 34, 49),
                0, 720, new Color(12, 49, 47)
        ));
        g.fillRect(0, 0, 1280, 720);

        g.setColor(new Color(28, 75, 69, 100));
        for (int x = 0; x < 1280; x += 48) {
            g.drawLine(x, 0, x, 720);
        }
        for (int y = 0; y < 720; y += 48) {
            g.drawLine(0, y, 1280, y);
        }

        drawEnvironment(g);
        drawRoads(g, panel);
        drawObstacles(g, panel);

        for (BuildingInfo b : panel.buildings) {
            drawBuilding(g, b);
        }

        drawPlayer(g, panel.player);
    }

    private static void drawEnvironment(Graphics2D g) {
        int[][] trees = {
            {100, 180}, {470, 120}, {800, 120},
            {1160, 160}, {110, 420}, {510, 650},
            {850, 650}, {1160, 610}, {80, 630},
            {850, 360}, {1120, 480}, {140, 265}
        };

        for (int[] t : trees) {
            g.setColor(new Color(4, 25, 30, 90));
            g.fillOval(t[0] - 17, t[1] + 10, 38, 13);

            g.setColor(new Color(93, 65, 43));
            g.fillRect(t[0] - 3, t[1] + 3, 7, 19);

            g.setColor(new Color(20, 116, 82));
            g.fillOval(t[0] - 17, t[1] - 17, 34, 32);

            g.setColor(new Color(37, 165, 111));
            g.fillOval(t[0] - 11, t[1] - 22, 22, 23);
        }

        int[][] lamps = {
            {430, 250}, {820, 280}, {470, 545},
            {850, 470}, {170, 370}, {1100, 430}
        };

        for (int[] p : lamps) {
            g.setColor(new Color(65, 80, 100));
            g.setStroke(new BasicStroke(4));

            g.drawLine(p[0], p[1], p[0], p[1] - 34);
            g.drawLine(p[0], p[1] - 34, p[0] + 12, p[1] - 34);

            g.setColor(new Color(95, 220, 255, 80));
            g.fillOval(p[0] + 5, p[1] - 42, 20, 20);

            g.setColor(new Color(120, 235, 255));
            g.fillOval(p[0] + 11, p[1] - 36, 8, 8);
        }
    }

    private static void drawRoads(Graphics2D g, GamePanel panel) {
        g.setStroke(new BasicStroke(38, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(new Color(12, 17, 29));
        for (Line2D l : panel.roads) g.draw(l);

        g.setStroke(new BasicStroke(32, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(new Color(64, 75, 86));
        for (Line2D l : panel.roads) g.draw(l);

        g.setStroke(new BasicStroke(
                2.5f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND,
                10, new float[]{13, 13}, 0
        ));
        g.setColor(new Color(224, 197, 89, 190));
        for (Line2D l : panel.roads) g.draw(l);
    }

    private static void drawCone(Graphics2D g, int x, int y) {
        Polygon p = new Polygon(
                new int[]{x, x - 9, x + 9},
                new int[]{y - 15, y + 5, y + 5}, 3
        );
        g.setColor(new Color(245, 128, 40));
        g.fillPolygon(p);

        g.setColor(Color.WHITE);
        g.fillRect(x - 6, y - 1, 12, 4);
    }

    private static void drawObstacles(Graphics2D g, GamePanel panel) {
        g.setColor(new Color(10, 12, 20, 150));
        g.fillRoundRect(592, 246, 38, 22, 5, 5);

        g.setColor(new Color(238, 145, 48));
        g.fillRoundRect(592, 238, 38, 18, 5, 5);

        g.setColor(Color.WHITE);
        g.setStroke(new BasicStroke(3));
        g.drawLine(600, 240, 608, 254);
        g.drawLine(614, 240, 622, 254);

        // Moving vehicle 1
        g.setColor(new Color(0, 0, 0, 100));
        g.fillOval((int) panel.car1X - 22, 552, 48, 15);

        g.setColor(new Color(190, 45, 55));
        g.fillRoundRect((int) panel.car1X - 23, 526, 46, 24, 8, 8);

        g.setColor(new Color(255, 180, 95));
        g.fillRoundRect((int) panel.car1X - 12, 529, 24, 9, 4, 4);

        g.setColor(new Color(22, 25, 34));
        g.fillOval((int) panel.car1X - 15, 545, 10, 10);
        g.fillOval((int) panel.car1X + 7, 545, 10, 10);

        // Moving vehicle 2
        int carY = (int) (235 + (panel.car2X - 280) * (35.0 / 700.0));

        g.setColor(new Color(0, 0, 0, 100));
        g.fillOval((int) panel.car2X - 23, carY + 9, 48, 13);

        g.setColor(new Color(30, 115, 210));
        g.fillRoundRect((int) panel.car2X - 24, carY - 15, 48, 25, 8, 8);

        g.setColor(new Color(140, 220, 255));
        g.fillRoundRect((int) panel.car2X - 12, carY - 12, 24, 10, 4, 4);

        g.setColor(new Color(22, 25, 34));
        g.fillOval((int) panel.car2X - 16, carY + 5, 10, 10);
        g.fillOval((int) panel.car2X + 8, carY + 5, 10, 10);

        drawCone(g, 520, 255);
        drawCone(g, 560, 255);
    }

    private static void drawBuilding(Graphics2D g, BuildingInfo b) {
        int x = b.x;
        int y = b.y;

        if (b.attacked) {
            g.setColor(new Color(255, 30, 50, 55));
            g.fillOval(x - 83, y - 80, 166, 150);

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
