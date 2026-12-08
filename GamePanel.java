import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.Timer;

/** Main game canvas managing game loop, input, collisions, and HUD rendering. */
public class GamePanel extends JPanel implements ActionListener {
    public static final int PANEL_WIDTH = 1200;
    public static final int PANEL_HEIGHT = 700;
    public static final int TARGET_FPS = 60;
    public static final int FRAME_DELAY_MS = 1000 / TARGET_FPS;

    private static final int DEFAULT_STATUS_DURATION = 240;
    private static final int MISSION_COMPLETE_DURATION = 600;
    private static final int SHORT_STATUS_DURATION = 120;
    private static final int PAUSE_STATUS_DURATION = 180;

    private static final int GRID_CELL_SIZE = 50;
    private static final int HUD_BAR_HEIGHT = 42;
    private static final String FONT_FAMILY = "Consolas";

    private Timer gameTimer;
    private Player player;
    private List<BuildingInfo> buildings;
    private List<NPC> npcs;

    private boolean upPressed, downPressed, leftPressed, rightPressed;
    private boolean sprintPressed;
    private boolean paused = false;
    private boolean missionComplete = false;

    private String statusMessage = "Explore Cyber City! Press [E] near buildings or NPCs.";
    private int statusTimer = DEFAULT_STATUS_DURATION;
    private BuildingInfo nearbyBuilding;
    private NPC nearbyNpc;
    private int pulseTick = 0;

    /** Initializes the game panel, input listeners, world state, and 60 FPS loop. */
    public GamePanel() {
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setBackground(new Color(10, 14, 24));
        setDoubleBuffered(true);
        setFocusable(true);
        initWorld();

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyPressed(e);
            }

            @Override
            public void keyReleased(KeyEvent e) {
                handleKeyReleased(e);
            }
        });
        gameTimer = new Timer(FRAME_DELAY_MS, this);
        gameTimer.start();
    }

    /** Initializes or resets the player, buildings, NPCs, and mission flags. */
    private void initWorld() {
        player = new Player("Agent Nova", PANEL_WIDTH / 2 - 16, PANEL_HEIGHT / 2 - 16);
        buildings = BuildingInfo.createDefaultCityBuildings();
        npcs = NPC.createDefaultCityNPCs();
        missionComplete = false;
        paused = false;
        resetMovementFlags();
        setStatus("Cyber City online. Explore all 5 districts!", DEFAULT_STATUS_DURATION);
    }

    /** Displays a status toast message for the specified number of frames. */
    private void setStatus(String message, int durationFrames) {
        this.statusMessage = message;
        this.statusTimer = durationFrames;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!paused && !missionComplete) {
            updateGame();
        }
        repaint();
    }

    /** Updates player movement, NPC patrols, proximity checks, and mission state. */
    private void updateGame() {
        if (player == null || buildings == null) return;

        pulseTick++;
        if (statusTimer > 0) {
            statusTimer--;
        }
        player.setSprinting(sprintPressed);
        updatePlayerMovement();

        if (npcs != null) {
            for (NPC npc : npcs) {
                npc.update(PANEL_WIDTH, PANEL_HEIGHT, buildings);
            }
        }

        int unlockedCount = BuildingInfo.unlockEligibleBuildings(buildings, player.getScore());
        if (unlockedCount > 0) {
            setStatus("ALERT: Nexus Citadel mainframe unlocked!", DEFAULT_STATUS_DURATION);
        }
        nearbyBuilding = BuildingInfo.findNearestBuilding(buildings, player);
        nearbyNpc = NPC.findNearestNPC(npcs, player);

        if (BuildingInfo.areAllVisited(buildings)) {
            missionComplete = true;
            setStatus("MISSION COMPLETE! All Cyber City sectors secured!", MISSION_COMPLETE_DURATION);
        }
    }

    /** Moves the player along X and Y axes with building collision resolution. */
    private void updatePlayerMovement() {
        if (player == null || buildings == null) return;

        int dx = 0;
        int dy = 0;
        if (upPressed) dy -= 1;
        if (downPressed) dy += 1;
        if (leftPressed) dx -= 1;
        if (rightPressed) dx += 1;
        if (dx == 0 && dy == 0) {
            return;
        }
        int prevX = player.getX();
        int prevY = player.getY();
        player.move(dx, 0, PANEL_WIDTH, PANEL_HEIGHT);
        if (BuildingInfo.collidesWithAny(buildings, player.getBounds())) {
            player.setPosition(prevX, player.getY());
        }
        player.move(0, dy, PANEL_WIDTH, PANEL_HEIGHT);
        if (BuildingInfo.collidesWithAny(buildings, player.getBounds())) {
            player.setPosition(player.getX(), prevY);
        }
    }

    /** Interacts with the nearest building or NPC within range. */
    private void handleInteraction() {
        if (nearbyBuilding != null) {
            String result = nearbyBuilding.interact(player);
            setStatus(result, DEFAULT_STATUS_DURATION);
            return;
        }
        if (nearbyNpc != null) {
            String dialogue = nearbyNpc.talk(player);
            setStatus(nearbyNpc.getName() + ": " + dialogue, 260);
            return;
        }
        setStatus("Nothing in range to interact with.", SHORT_STATUS_DURATION);
    }

    /** Handles keyboard press events for movement, sprint, interaction, and controls. */
    private void handleKeyPressed(KeyEvent e) {
        if (e == null) return;

        int keyCode = e.getKeyCode();
        if (keyCode == KeyEvent.VK_W || keyCode == KeyEvent.VK_UP) {
            upPressed = true;
        }
        if (keyCode == KeyEvent.VK_S || keyCode == KeyEvent.VK_DOWN) {
            downPressed = true;
        }
        if (keyCode == KeyEvent.VK_A || keyCode == KeyEvent.VK_LEFT) {
            leftPressed = true;
        }
        if (keyCode == KeyEvent.VK_D || keyCode == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        }
        if (keyCode == KeyEvent.VK_SHIFT) {
            sprintPressed = true;
        }
        if (keyCode == KeyEvent.VK_E && !paused && !missionComplete) {
            handleInteraction();
        }
        if (keyCode == KeyEvent.VK_P) {
            togglePause();
        }
        if (keyCode == KeyEvent.VK_R) {
            initWorld();
        }
    }

    /** Resets movement and sprint flags when keys are released. */
    private void handleKeyReleased(KeyEvent e) {
        if (e == null) return;

        int keyCode = e.getKeyCode();
        if (keyCode == KeyEvent.VK_W || keyCode == KeyEvent.VK_UP) {
            upPressed = false;
        }
        if (keyCode == KeyEvent.VK_S || keyCode == KeyEvent.VK_DOWN) {
            downPressed = false;
        }
        if (keyCode == KeyEvent.VK_A || keyCode == KeyEvent.VK_LEFT) {
            leftPressed = false;
        }
        if (keyCode == KeyEvent.VK_D || keyCode == KeyEvent.VK_RIGHT) {
            rightPressed = false;
        }
        if (keyCode == KeyEvent.VK_SHIFT) {
            sprintPressed = false;
        }
    }

    /** Renders the city grid, buildings, NPCs, player, HUD, and overlay banners. */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        drawCityGrid(g2d);

        for (BuildingInfo building : buildings) {
            building.draw(g2d, building == nearbyBuilding, pulseTick);
        }
        for (NPC npc : npcs) {
            npc.draw(g2d, npc == nearbyNpc, pulseTick);
        }
        player.draw(g2d, pulseTick);
        drawHud(g2d);

        if (paused) {
            drawOverlayBanner(g2d, "SIMULATION PAUSED", "Press [P] to resume or [R] to restart");
        } else if (missionComplete) {
            drawOverlayBanner(g2d, "CYBER CITY SECURED!", "Final Score: " + player.getScore() + " | Press [R] to play again");
        }
    }

    /** Draws the background cyber grid and main city roadways. */
    private void drawCityGrid(Graphics2D g2d) {
        g2d.setColor(new Color(20, 32, 52));
        for (int x = 0; x < PANEL_WIDTH; x += GRID_CELL_SIZE) {
            g2d.drawLine(x, 0, x, PANEL_HEIGHT);
        }
        for (int y = 0; y < PANEL_HEIGHT; y += GRID_CELL_SIZE) {
            g2d.drawLine(0, y, PANEL_WIDTH, y);
        }

        g2d.setColor(new Color(26, 34, 48));
        g2d.fillRect(0, 315, PANEL_WIDTH, 70);
        g2d.fillRect(565, 0, 70, PANEL_HEIGHT);

        drawRoadMarkings(g2d);
    }

    /** Draws dashed neon center markings along the main roads. */
    private void drawRoadMarkings(Graphics2D g2d) {
        g2d.setColor(new Color(0, 210, 230, 95));
        for (int x = 15; x < PANEL_WIDTH; x += 40) {
            g2d.fillRect(x, 348, 20, 4);
        }
        for (int y = 15; y < PANEL_HEIGHT; y += 40) {
            g2d.fillRect(598, y, 4, 20);
        }
    }

    /** Renders the top telemetry bar and bottom status toast notification. */
    private void drawHud(Graphics2D g2d) {
        g2d.setColor(new Color(8, 12, 22, 215));
        g2d.fillRect(0, 0, PANEL_WIDTH, HUD_BAR_HEIGHT);

        g2d.setColor(new Color(0, 240, 255, 130));
        g2d.drawLine(0, HUD_BAR_HEIGHT, PANEL_WIDTH, HUD_BAR_HEIGHT);
        g2d.setFont(new Font(FONT_FAMILY, Font.BOLD, 15));

        g2d.setColor(new Color(0, 255, 220));
        g2d.drawString("AGENT: " + player.getName(), 18, 26);

        g2d.setColor(Color.WHITE);
        g2d.drawString("SCORE: " + player.getScore() + "   |   ENERGY: " + player.getEnergy() + "%", 230, 26);

        int visited = BuildingInfo.countVisited(buildings);
        g2d.setColor(new Color(255, 210, 90));
        g2d.drawString("DISTRICTS: " + visited + "/" + buildings.size(), 560, 26);

        g2d.setColor(new Color(170, 195, 220));
        g2d.setFont(new Font(FONT_FAMILY, Font.PLAIN, 13));
        g2d.drawString("[WASD] Move  [SHIFT] Sprint  [E] Interact  [P] Pause  [R] Reset", 760, 26);

        if (statusTimer > 0 && statusMessage != null) {
            g2d.setColor(new Color(10, 16, 28, 225));
            g2d.fillRoundRect(220, PANEL_HEIGHT - 54, 760, 36, 12, 12);
            g2d.setColor(new Color(0, 240, 255));
            g2d.drawRoundRect(220, PANEL_HEIGHT - 54, 760, 36, 12, 12);
            g2d.setFont(new Font(FONT_FAMILY, Font.BOLD, 14));
            g2d.drawString(statusMessage, 242, PANEL_HEIGHT - 31);
        }
    }

    /** Draws a centered modal overlay banner for pause and victory states. */
    private void drawOverlayBanner(Graphics2D g2d, String title, String subtitle) {
        g2d.setColor(new Color(5, 8, 16, 185));
        g2d.fillRect(0, 0, PANEL_WIDTH, PANEL_HEIGHT);

        g2d.setColor(new Color(14, 22, 38, 240));
        g2d.fillRoundRect(320, 260, 560, 160, 18, 18);
        g2d.setColor(new Color(0, 255, 220));
        g2d.drawRoundRect(320, 260, 560, 160, 18, 18);

        g2d.setFont(new Font(FONT_FAMILY, Font.BOLD, 30));
        g2d.drawString(title, 415, 325);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font(FONT_FAMILY, Font.PLAIN, 16));
        g2d.drawString(subtitle, 385, 370);
    }

    /** Resets all directional and sprint key flags to false. */
    private void resetMovementFlags() {
        upPressed = false;
        downPressed = false;
        leftPressed = false;
        rightPressed = false;
        sprintPressed = false;
    }

    /** Toggles simulation pause state and clears held movement keys when paused. */
    private void togglePause() {
        if (missionComplete) return;
        paused = !paused;
        if (paused) resetMovementFlags();
        setStatus(paused ? "Simulation PAUSED. Press [P] to resume." : "Simulation resumed.", PAUSE_STATUS_DURATION);
    }

    /** Returns true if the simulation is currently paused. */
    public boolean isPaused() {
        return paused;
    }

    /** Returns true if all city sectors have been secured. */
    public boolean isMissionComplete() {
        return missionComplete;
    }

    /** Returns the active player instance. */
    public Player getPlayer() {
        return player;
    }
}