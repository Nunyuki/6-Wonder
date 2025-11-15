
import javax.swing.*;
import java.awt.*;



/**
 * A test class for the MainMenuPanel.
 */
public class MainMenuTest {

    /**
     * The main method to run the MainMenuPanel test.
     *
     * @param args the command-line arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainMenuTest::runTest);
    }

    private static void runTest() {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        // Create an instance of the main.MainMenuPanel
        MainMenuPanel mainMenuPanel = new MainMenuPanel(null);

        // Create a label with a custom action
        JLabel customLabel = mainMenuPanel.createClickableLabel("Custom Label", 24, () -> {
            System.out.println("Custom Label clicked");
            JOptionPane.showMessageDialog(null, "Custom Label clicked");
        });
        panel.add(customLabel);

        // Create a label with a window closing action
        JLabel closeLabel = mainMenuPanel.createClickableLabel("Close", 24, frame::dispose);
        panel.add(closeLabel);

        frame.add(panel);
        frame.setVisible(true);
    }
}
