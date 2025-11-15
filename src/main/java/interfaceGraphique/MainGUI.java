package interfaceGraphique;

import javafx.application.Application;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Screen;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.File;
import java.util.Objects;

/**
 * The main GUI class for the Seven Wonders game.
 */
public class MainGUI extends Application {
    private static final Logger logger = LoggerFactory.getLogger(MainGUI.class);

    /**
     * Start method called by JavaFX to initialize the main GUI stage.
     *
     * @param stage the primary stage for the application
     */
    @Override
    public void start(Stage stage) {
        logger.info("Starting Seven Wonders GUI");

        Scene mainScene = new MainMenu(stage).createMainScene();

        // Activate full-screen mode
        Screen screen = Screen.getPrimary();
        Rectangle2D bounds = screen.getVisualBounds();
        stage.setX(bounds.getMinX());
        stage.setY(bounds.getMinY());
        stage.setWidth(bounds.getWidth());
        stage.setHeight(bounds.getHeight());
        stage.setFullScreen(true);

        // Set the stage title and show the main stage
        stage.setTitle("Seven Wonders");
        stage.setScene(mainScene);
        stage.setResizable(false);
        Image iconImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../icon.png")));
        stage.getIcons().add(iconImage);
        stage.show();

        try {
            File audioFile = new File(Objects.requireNonNull(getClass().getResource("../Marco.wav")).getPath());
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            Clip backgroundMusic = AudioSystem.getClip();
            backgroundMusic.open(audioStream);
            backgroundMusic.loop(Clip.LOOP_CONTINUOUSLY);
            backgroundMusic.start();
        } catch (Exception e) {
            System.out.println("Error playing background music: " + e.getMessage());
        }
    }
}