import javax.swing.*;
import java.awt.event.*;

public class InputHandler {

    public static void setupControls(GamePanel panel) {
        int[] codes = {
            KeyEvent.VK_W, KeyEvent.VK_A,
            KeyEvent.VK_S, KeyEvent.VK_D,