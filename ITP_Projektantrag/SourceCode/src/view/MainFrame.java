package view;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.File;

/**
 * Main application window containing the persistent Wordery header bar
 * and a CardLayout container for switching between views.
 */
public class MainFrame extends JFrame {
    public static final String CARD_MENU = "MENU";
    public static final String CARD_QUIZ = "QUIZ";
    public static final String CARD_GAME = "GAME";
    public static final String CARD_MANAGEMENT = "MANAGEMENT";
    public static final String CARD_RESULT = "RESULT";

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentPanel = new JPanel(cardLayout);

    private final MenuView menuView = new MenuView();
    private final QuizView quizView = new QuizView();
    private final GameView gameView = new GameView();
    private final ManagementView managementView = new ManagementView();
    private final ResultView resultView = new ResultView();

    private final JButton highscoreButton;
    private final JButton settingsButton;

    public MainFrame() {
        super("Wordery – Lernspiel");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(820, 540));
        setSize(900, 580);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        loadAppIcon();

        JPanel headerBar = new JPanel(new BorderLayout());
        headerBar.setBackground(UiTheme.HEADER_BLUE);
        headerBar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel spacerLeft = new JLabel(" ");
        spacerLeft.setPreferredSize(new Dimension(96, 28));

        JLabel titleLabel = new JLabel("Wordery", SwingConstants.CENTER);
        titleLabel.setFont(UiTheme.LOGO_FONT);
        titleLabel.setForeground(new Color(0x1E, 0x29, 0x3B));

        JPanel headerIcons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        headerIcons.setOpaque(false);

        highscoreButton = createHeaderIconButton("★", "Highscore anzeigen");
        settingsButton = createHeaderIconButton("⚙", "Einstellungen");

        headerIcons.add(highscoreButton);
        headerIcons.add(settingsButton);

        headerBar.add(spacerLeft, BorderLayout.WEST);
        headerBar.add(titleLabel, BorderLayout.CENTER);
        headerBar.add(headerIcons, BorderLayout.EAST);

        contentPanel.add(menuView, CARD_MENU);
        contentPanel.add(quizView, CARD_QUIZ);
        contentPanel.add(gameView, CARD_GAME);
        contentPanel.add(managementView, CARD_MANAGEMENT);
        contentPanel.add(resultView, CARD_RESULT);

        add(headerBar, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }

    private JButton createHeaderIconButton(String symbol, String tooltip) {
        JButton btn = new JButton(symbol);
        btn.setFont(new Font("SansSerif", Font.BOLD, 20));
        btn.setForeground(new Color(0x1E, 0x29, 0x3B));
        btn.setToolTipText(tooltip);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void loadAppIcon() {
        File iconFile = new File("UI/Icon.png");
        if (!iconFile.exists()) {
            iconFile = new File("../UI/Icon.png");
        }
        if (iconFile.exists()) {
            setIconImage(new ImageIcon(iconFile.getAbsolutePath()).getImage());
        }
    }

    public void showCard(String cardName) {
        cardLayout.show(contentPanel, cardName);
    }

    public MenuView getMenuView() {
        return menuView;
    }

    public QuizView getQuizView() {
        return quizView;
    }

    public GameView getGameView() {
        return gameView;
    }

    public ManagementView getManagementView() {
        return managementView;
    }

    public ResultView getResultView() {
        return resultView;
    }

    public JButton getHighscoreButton() {
        return highscoreButton;
    }

    public JButton getSettingsButton() {
        return settingsButton;
    }
}
