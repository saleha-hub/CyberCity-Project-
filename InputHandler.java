import javax.swing.*;
import java.awt.event.*;

public class InputHandler {

    public static void setupControls(GamePanel panel) {
        int[] codes = {
            KeyEvent.VK_W, KeyEvent.VK_A,
            KeyEvent.VK_S, KeyEvent.VK_D,
            KeyEvent.VK_UP, KeyEvent.VK_DOWN,
            KeyEvent.VK_LEFT, KeyEvent.VK_RIGHT,
            KeyEvent.VK_1, KeyEvent.VK_2, KeyEvent.VK_3,
            KeyEvent.VK_R
        };

        for (int code : codes) {
            panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                    KeyStroke.getKeyStroke(code, 0, false),
                    "press" + code
            );
            panel.getActionMap().put("press" + code, new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    panel.keys.add(code);

                    if (code == KeyEvent.VK_1) panel.chooseOption(0);
                    if (code == KeyEvent.VK_2) panel.chooseOption(1);
                    if (code == KeyEvent.VK_3) panel.chooseOption(2);

                    if (code == KeyEvent.VK_R && panel.gameOver) {
                        panel.restart();
                    }
                }
            });
            panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke(code, 0, true),
                    "release" + code
            );
            panel.getActionMap().put("release" + code, new AbstractAction() {
               @Override
                public void actionPerformed(ActionEvent e) {
                    panel.keys.remove(code);
                }
            });
        }
    }
    public static void setupMouse(GamePanel panel) {
        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (panel.gameOver || panel.attackManager.activeAttack == null
                        || !panel.nearAttackedBuilding) return;

                double sx = panel.getWidth() / 1280.0;
                double sy = panel.getHeight() / 720.0;

                int mx = (int) (e.getX() / sx);
                int my = (int) (e.getY() / sy);

                for (int i = 0; i < panel.optionRects.size(); i++) {
                    if (panel.optionRects.get(i).contains(mx, my)) {
                        panel.chooseOption(i);
                        break;
                    }
                }
            }
        });
    }
}









 









