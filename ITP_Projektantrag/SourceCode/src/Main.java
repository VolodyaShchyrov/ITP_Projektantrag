import controller.GameController;
import model.Dictionary;
import model.GameSession;
import view.MainFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import view.UiTheme;

/**
 * Application entry point for Wordery.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Default Swing look and feel is fine if system L&F is unavailable.
            }
            UiTheme.applyGlobalFontDefaults();

            Dictionary dictionary = new Dictionary();
            GameSession session = new GameSession();
            MainFrame mainFrame = new MainFrame();
            new GameController(dictionary, session, mainFrame);
            mainFrame.setVisible(true);
        });
    }
}
