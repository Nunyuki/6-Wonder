package interfaceGraphique;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;

/**
 * The MainMenu class represents the main menu of the application.
 */
public class MainMenu {

    private static final Logger logger = LoggerFactory.getLogger(MainMenu.class);
    private final Stage stage;

    /**
     * Constructs a MainMenu object with the specified stage.
     *
     * @param stage the JavaFX stage to associate with the main menu
     */
    public MainMenu(Stage stage) {
        this.stage = stage;
    }

    /**
     * Displays the rules image in a separate stage.
     *
     */
    private void showRulesImage() {
        // Create a new stage to show the rules image
        Stage rulesStage = new Stage();
        rulesStage.setTitle("Rules");

        // Create the image view and load the rules image
        Image rulesImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../rules2.png")));
        ImageView imageView = new ImageView(rulesImage);
        imageView.setFitHeight(637);
        imageView.setFitWidth(900);

        // Create a VBox to hold the image view
        VBox root = new VBox(imageView);
        root.setAlignment(Pos.CENTER);

        // Create a scene and add it to the stage
        Scene scene = new Scene(root);
        rulesStage.setScene(scene);

        // Set icon
        Image iconImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../icon.png")));
        rulesStage.getIcons().add(iconImage);

        // Show the stage
        rulesStage.show();
    }

    /**
     * Creates the main menu scene.
     *ja
     * @return the main menu scene
     */
    public Scene createMainScene() {
        // Create the background image
        Image backgroundImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../mainemptybig.png")));
        //TODO(); Mettre en full screen et resize selon la taille de l'écran

        // Create the background image view
        BackgroundImage backgroundImageView = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                new BackgroundSize(
                        BackgroundSize.AUTO,
                        BackgroundSize.AUTO,
                        false,
                        false,
                        true,
                        true
                )
        );
        // Create the background
        Background background = new Background(backgroundImageView);

        // 7 Wonders logo
        Image logoImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../7wonderslogo.png")));
        ImageView logoView = new ImageView(logoImage);
        logoView.setStyle("-fx-background-color: transparent;");

        // Create main buttons
        Image playImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../playbutton.png")));
        ImageView playView = new ImageView(playImage);
        Button playButton = new Button("", playView);
        playButton.setBackground(null);

        Image optionsImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../reglesbutton.png")));
        ImageView optionsView = new ImageView(optionsImage);
        Button optionsButton = new Button("", optionsView);
        optionsButton.setBackground(null);

        Image exitImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../exitbutton.png")));
        ImageView exitView = new ImageView(exitImage);
        Button exitButton = new Button("", exitView);
        exitButton.setBackground(null);

        // Add action event handlers
        playButton.setOnAction(e -> {
            Image newBackgroundImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../mainemptybig.png")));
            BackgroundImage newBackgroundImageView = new BackgroundImage(
            		newBackgroundImage,
            		BackgroundRepeat.NO_REPEAT, 
            		BackgroundRepeat.NO_REPEAT, 
            		BackgroundPosition.DEFAULT, 
            		new BackgroundSize(
                             BackgroundSize.AUTO,
                             BackgroundSize.AUTO,
                             false,
                             false,
                             true,
                             true
                     ));
            Background newBackground = new Background(newBackgroundImageView);
            CreatePlayers cp = new CreatePlayers(stage, newBackground, newBackgroundImage);
            Scene createPlayerScene = cp.createPlayersScene();
            stage.setScene(createPlayerScene);

            //stage.setScene(scene2);
        });
        optionsButton.setOnAction(e -> showRulesImage());
        exitButton.setOnAction(e -> {
            Platform.exit(); // Exit the program
        });

        // Set the background to the VBox layout
        VBox root = new VBox(10); // 10 is the spacing between buttons
        root.setAlignment(Pos.BOTTOM_CENTER); // Center align the buttons
        root.getChildren().addAll(logoView, playButton, optionsButton, exitButton);

        // Add some spacing at the bottom of the VBox
        root.setPadding(new Insets(0, 0, 40, 0));

        root.setBackground(background);

        // Create a scene and add it to the stage
        return new Scene(root, backgroundImage.getWidth(), backgroundImage.getHeight());

    }
}