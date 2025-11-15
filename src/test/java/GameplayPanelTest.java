import javax.swing.*;
import java.awt.*;

/**
 * A test class for the GameplayPanel class.
 */
public class GameplayPanelTest {

    /**
     * The main method to run the test.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(GameplayPanelTest::runTest);
    }

    /**
     * Runs the test.
     */
    private static void runTest() {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);

        // Create an instance of GameplayPanel
        GameplayPanel gameplayPanel = new GameplayPanel(null);

        // Test the createClickableLabel method
        JLabel label = gameplayPanel.createClickableLabel("Test Label", 24, () -> {
            System.out.println("Label clicked");
            JOptionPane.showMessageDialog(null, "Label clicked");
        });

        // Test the paintComponent method
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.RED);
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        panel.add(label);
        frame.add(panel);
        frame.setVisible(true);
    }
}
