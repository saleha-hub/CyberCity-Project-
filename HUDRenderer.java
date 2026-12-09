import java.awt.*;

public class HUDRenderer {
    public static void drawHUD(Graphics2D g, GamePanel panel) {
        panel.optionRects.clear();
        // Top information panel
        g.setColor(new Color(4, 10, 25, 235));
        g.fillRoundRect(18, 15, 1244, 83, 18, 18);
        g.setColor(Color.CYAN);
        g.setStroke(new BasicStroke(2));
        g.drawRoundRect(18, 15, 1244, 83, 18, 18);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 22));
        g.drawString("CYBER CITY", 38, 47);

        g.setFont(new Font("Arial", Font.PLAIN, 15));
        g.setColor(new Color(165, 205, 225));
        g.drawString(
                "Player: " + panel.playerName +
                "   |   Score: " + panel.score +
                "   |   Lives: " + panel.player.lives + "/3",
                39, 73
        );
        // Top alert panel
        g.setColor(new Color(12, 24, 45));
        g.fillRoundRect(410, 27, 480, 48, 10, 10);
        g.setColor(Color.CYAN);
        g.drawRoundRect(410, 27, 480, 48, 10, 10);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 14));

        BuildingInfo activeAttack = panel.attackManager.activeAttack;
        String alert = activeAttack == null
                ? "CITY STATUS: MONITORING"
                : "ALERT: " + activeAttack.name + " - " + activeAttack.attack;

        g.drawString(alert, 426, 47);

        g.setColor(new Color(165, 200, 220));
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString(panel.status, 426, 65);

        // Show mitigation panel only near attacked building
        if (activeAttack != null && panel.nearAttackedBuilding) {
            drawMitigationPanel(g, panel);
        }

        // Controls panel
        g.setColor(new Color(3, 10, 24, 225));
        g.fillRoundRect(18, 620, 620, 80, 12, 12);

        g.setColor(Color.CYAN);
        g.drawRoundRect(18, 620, 620, 80, 12, 12);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("CONTROLS", 34, 643);

        g.setFont(new Font("Arial", Font.PLAIN, 13));
        g.drawString("WASD / ARROWS: Move on roads", 34, 663);
        g.drawString("1, 2, 3 / Mouse: Select mitigation option", 34, 683);

        // Game Over screen
        if (panel.gameOver) {
            g.setColor(new Color(0, 0, 0, 200));
            g.fillRect(0, 0, 1280, 720);

            g.setColor(new Color(9, 20, 43));
            g.fillRoundRect(340, 235, 600, 245, 20, 20);

            g.setColor(new Color(255, 60, 80));
            g.setStroke(new BasicStroke(3));
            g.drawRoundRect(340, 235, 600, 245, 20, 20);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 38));
            g.drawString("MISSION FAILED", 470, 300);

            g.setFont(new Font("Arial", Font.PLAIN, 17));
            String reason = panel.player.lives <= 0
                    ? "You lost all 3 lives by hitting obstacles."
                    : "Attack timer expired. Cyber City was breached.";

            g.drawString(reason, 390, 345);
            g.drawString("Final Score: " + panel.score, 500, 385);

            g.setColor(Color.CYAN);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("PRESS R TO RESTART", 465, 430);
        }
    }
    private static void drawMitigationPanel(Graphics2D g, GamePanel panel) {
        panel.optionRects.clear();
        BuildingInfo activeAttack = panel.attackManager.activeAttack;
        double attackRemaining = panel.attackManager.attackRemaining;

        int panelX = activeAttack.x > 640 ? 20 : 900;

        Graphics2D p = (Graphics2D) g.create();
        p.translate(panelX - 900, 0);

        Graphics2D p = (Graphics2D) g.create();
        p.translate(panelX - 900, 0);

        p.setColor(new Color(25, 8, 25, 245));
        p.fillRoundRect(900, 110, 362, 485, 14, 14);

        p.setColor(new Color(0, 210, 255));
        p.setStroke(new BasicStroke(2));
        p.drawRoundRect(900, 110, 362, 485, 14, 14);

        p.setColor(Color.WHITE);
        p.setFont(new Font("Arial", Font.BOLD, 23));
        p.drawString("THREAT DETECTED", 920, 145);

        p.setColor(activeAttack.glow);
        p.setFont(new Font("Arial", Font.BOLD, 15));
        p.drawString(activeAttack.name + " / " + activeAttack.attack, 920, 177);

        p.setColor(Color.WHITE);
        p.setFont(new Font("Arial", Font.PLAIN, 15));
        p.drawString("Severity: " + activeAttack.severity, 920, 205);

        p.setColor(Color.WHITE);
        p.setFont(new Font("Arial", Font.BOLD, 16));
        p.drawString("TIME LEFT: " + (int) Math.ceil(attackRemaining) + " SEC", 920, 239);

        // Timer bar
        p.setColor(new Color(255, 65, 75));
        p.fillRoundRect(920, 252, 320, 11, 6, 6);

        p.setColor(new Color(65, 220, 150));
        int barWidth = (int) (320 * Math.max(0, attackRemaining / 30.0));
        p.fillRoundRect(920, 252, barWidth, 11, 6, 6);

        Question question = activeAttack.questions[activeAttack.completed];

        p.setColor(new Color(80, 240, 160));
        p.setFont(new Font("Arial", Font.BOLD, 16));
        p.drawString("BUILDING REACHED!", 920, 295);

        p.setColor(Color.WHITE);
        p.setFont(new Font("Arial", Font.BOLD, 14));
        p.drawString("MITIGATION QUESTION " + (activeAttack.completed + 1) + "/3", 920, 328);

        p.setColor(new Color(190, 225, 245));
        p.setFont(new Font("Arial", Font.PLAIN, 14));
        drawWrapped(p, question.prompt, 920, 354, 315);

        // Three selectable options
        for (int i = 0; i < 3; i++) {
            int oy = 382 + i * 58;
            Rectangle rect = new Rectangle(panelX + 20, oy, 320, 48);
            panel.optionRects.add(rect);

            p.setColor(new Color(0, 195, 255));
            p.setStroke(new BasicStroke(1.5f));
            p.drawRoundRect(920, oy, 320, 48, 9, 9);

            p.setColor(Color.WHITE);
            p.setFont(new Font("Arial", Font.BOLD, 14));
            p.drawString((i + 1) + ".", 932, oy + 28);

            p.setFont(new Font("Arial", Font.PLAIN, 13));
            drawWrapped(p, question.options[i], 957, oy + 19, 270);
        }

        p.setColor(new Color(100, 220, 255));
        p.setFont(new Font("Arial", Font.BOLD, 13));
        p.drawString("CLICK OPTION OR PRESS 1, 2, 3", 920, 570);

        p.dispose();
    }
    private static void drawWrapped(Graphics2D g, String text, int x, int y, int width) {
        FontMetrics fm = g.getFontMetrics();
        StringBuilder line = new StringBuilder();
        for (String word : text.split(" ")) {
            String test = line.length() == 0 ? word : line + " " + word;
            if (fm.stringWidth(test) > width) {
                g.drawString(line.toString(), x, y);
                y += 19;
                line = new StringBuilder(word);
            }
            else {
                line = new StringBuilder(test);
            }
        }
        if (line.length() > 0) {
            g.drawString(line.toString(), x, y);
        }
    }
}























        
        




















   
