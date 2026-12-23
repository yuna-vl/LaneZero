
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.InputStream;

public class Racing extends JFrame {
    private final InputManager inputManager;
    private final GamePanel gamePanel;

    public Racing() {
        super("LaneZero");

        // Setup Window size and properties
        setSize(756, 539);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        setAppIcon();

        // Instantiate core managers
        inputManager = new InputManager();
        gamePanel = new GamePanel(inputManager);

        // Add drawing panel
        add(gamePanel);

        // Attach inputs
        addKeyListener(inputManager);
        gamePanel.addKeyListener(inputManager);

        // Intercept typing for name input in leaderboard
        KeyAdapter typingAdapter = new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                gamePanel.handleTyping(e);
            }

            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
                    gamePanel.handleTyping(e);
                }
            }
        };

        addKeyListener(typingAdapter);
        gamePanel.addKeyListener(typingAdapter);

        setVisible(true);

        // Ensure focus
        gamePanel.requestFocus();
        gamePanel.requestFocusInWindow();
    }

    private void setAppIcon() {
        try {
            Image icon = null;
            try (InputStream is = Racing.class.getResourceAsStream("/LaneZero.png")) {
                if (is != null) {
                    icon = ImageIO.read(is);
                }
            }

            if (icon == null) {
                File f = new File("assets/LaneZero.png");
                if (f.exists()) {
                    icon = ImageIO.read(f);
                }
            }

            if (icon != null) {
                setIconImage(icon);
                if (Taskbar.isTaskbarSupported()) {
                    Taskbar taskbar = Taskbar.getTaskbar();
                    if (taskbar.isSupported(Taskbar.Feature.ICON_IMAGE)) {
                        taskbar.setIconImage(icon);
                    }
                }
            }
        } catch (Exception ignored) {}
    }

    public static void main(String[] args) {
        System.setProperty("apple.awt.application.name", "LaneZero");
        // Run UI construction on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(Racing::new);
    }
}
