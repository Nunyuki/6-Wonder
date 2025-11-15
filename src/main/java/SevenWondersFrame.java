import java.io.File;
import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;
import javax.swing.*;

/**
 * The main frame of the Seven Wonders game.
 */
public class SevenWondersFrame extends JFrame {
    private final JPanel mainMenuPanel = new MainMenuPanel(this);
    private final JPanel gameplayPanel = new GameplayPanel(this);

    /**
     * Constructs a new instance of the SevenWondersFrame.
     *
     * @param frameName the name of the frame
     */
    public SevenWondersFrame(String frameName) {
        super(frameName);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600); // Définir les dimensions souhaitées de la fenêtre
        setUndecorated(true);

        try {
            URL resourceUrl = SevenWondersFrame.class.getResource("icon.png");
            assert resourceUrl != null;
            setIconImage(ImageIO.read(new File(resourceUrl.getFile())));
        } catch (IOException e) {
            System.out.println("Could not load icon!");
        }


        setGameState(GameState.MAIN_MENU);

        setVisible(true);
    }

    /**
     * Sets the game state.
     *
     * @param state the game state to set
     */
    public void setGameState(GameState state) {

        // Show the appropriate panel based on the game state
        if (state == GameState.MAIN_MENU) {
            getContentPane().removeAll();
            getContentPane().add(mainMenuPanel);
        } else if (state == GameState.GAMEPLAY) {
            getContentPane().removeAll();
            getContentPane().add(gameplayPanel);
        }
        revalidate();
        repaint();
    }
}
