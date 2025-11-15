import game.SevenWonders;
import interfaceGraphique.CreatePlayers;
import interfaceGraphique.MainGUI;
import javafx.application.Application;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MainGame {

    private static final Logger logger = LoggerFactory.getLogger(MainGame.class);
    public static void main(String[] args) {
        SevenWonders game = new SevenWonders();
        CreatePlayers.setGame(game);
        logger.info("Launching Seven Wonders game");
        Application.launch(MainGUI.class, args);
    }
}
