import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/**
 * A game panel that displays a background image and contains clickable labels.
 */
public class GameplayPanel extends JPanel {
	/**
     * The color used to highlight labels when hovered over.
     */
    public static final Color GOLD = new Color(166, 131, 60);

    private final Image backgroundImage;
    private final Map<JLabel, Runnable> clickActions;
    private final SevenWondersFrame frame;

    /**
     * Constructs a GameplayPanel.
     *
     * @param frame the main frame of the application
     */
    public GameplayPanel(SevenWondersFrame frame) {
        this.frame = frame;

        // Load the background image
        URL resourceUrl3 = SevenWondersFrame.class.getResource("rules.png");
        assert resourceUrl3 != null;
        backgroundImage = new ImageIcon(resourceUrl3.getFile()).getImage();

        // Initialize the map of clickable labels and their actions
        clickActions = new HashMap<>();

        // Create the clickable labels and their actions
        JLabel quitLabel = createClickableLabel("<- Back", 72, this::handleQuitButtonClick);
        JLabel startLabel = createClickableLabel("Play ->", 72, this::handleStartButtonClick);

        // Set the panel layout as BorderLayout
        setLayout(new BorderLayout());
        setOpaque(false);

        // Create a panel for the labels and set its layout as FlowLayout
        JPanel labelsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        labelsPanel.setOpaque(false);

        // Add the labels to the panel
        labelsPanel.add(quitLabel);
        labelsPanel.add(Box.createRigidArea(new Dimension(100, 0))); // Add horizontal gap between labels
        labelsPanel.add(startLabel);

        // Add the labels panel to the bottom of the main panel
        add(labelsPanel, BorderLayout.SOUTH);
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

    /**
     * Handles the action when the "Back" label is clicked.
     */
    public void handleQuitButtonClick() {
        frame.setGameState(GameState.MAIN_MENU);
    }

    /**
     * Handles the action when the "Play" label is clicked.
     */
    private void handleStartButtonClick() {
        System.out.println("Start button clicked!");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the background image
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
}
