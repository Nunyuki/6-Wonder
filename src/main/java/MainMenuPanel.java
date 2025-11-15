import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;


/**
 * A panel that displays the main menu of the game with clickable labels.
 */
public class MainMenuPanel extends JPanel {

	/**
     * The color used to highlight labels when hovered over.
     */
    public static final Color GOLD = new Color(166, 131, 60);

    private final Image backgroundImage;
    private final Map<JLabel, Runnable> clickActions;
    private final SevenWondersFrame frame;

    /**
     * Constructs a MainMenuPanel.
     *
     * @param frame the main frame of the application
     */
    public MainMenuPanel(SevenWondersFrame frame) {
        this.frame = frame;

        // Load the background image
        URL resourceUrl2 = SevenWondersFrame.class.getResource("mainmenu.png");
        assert resourceUrl2 != null;
        backgroundImage = new ImageIcon(resourceUrl2.getFile()).getImage();

        // Initialize the map of clickable labels and their actions
        clickActions = new HashMap<>();

        // Create the clickable labels and their actions
        JLabel startLabel = createClickableLabel("Play", 72, this::handleStartButtonClick);
        JLabel quitLabel = createClickableLabel("Quit", 72, this::handleQuitButtonClick);

        // Set the panel layout as BoxLayout with Y_AXIS orientation
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(50, 0, 50, 0)); // Add vertical gap

        // Add empty components for spacing
        add(Box.createVerticalGlue());
        add(Box.createRigidArea(new Dimension(0, 150)));

        // Add the labels to the panel
        add(startLabel);
        add(Box.createRigidArea(new Dimension(0, 20)));
        add(quitLabel);

        // Add empty components for spacing
        add(Box.createRigidArea(new Dimension(0, 30)));
        add(Box.createVerticalGlue());
    }

    /**
     * Creates a clickable label with the specified text, font size, and action.
     *
     * @param text     the text of the label
     * @param fontSize the font size of the label
     * @param action   the action to be executed when the label is clicked
     * @return the created clickable label
     */
    public JLabel createClickableLabel(String text, int fontSize, Runnable action) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Berlin Sans FB", Font.PLAIN, fontSize));
        label.setForeground(Color.WHITE);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                action.run();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                label.setForeground(GOLD);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                label.setForeground(Color.WHITE);
            }
        });
        clickActions.put(label, action);
        return label;
    }

    private void handleStartButtonClick() {
        frame.setGameState(GameState.GAMEPLAY);
    }

    private void handleQuitButtonClick() {
        System.exit(0);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Draw the background image
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
}
