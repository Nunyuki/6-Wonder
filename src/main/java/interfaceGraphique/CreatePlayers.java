package interfaceGraphique;

import game.SevenWonders;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Objects;

/**
 * Class representing the scene for creating player names in the game.
 */
public class CreatePlayers {

        private static final Logger logger = LoggerFactory.getLogger(CreatePlayers.class);

    
    private final Stage stage;
    private final Background background;
    private final Image backgroundImage;
    private int numberOfPlayers;
    private static SevenWonders game;


    /**
     * Constructs a interfaceGraphique.CreatePlayers object.
     *
     * @param stage           the JavaFX stage
     * @param background      the background of the scene
     * @param backgroundImage the image for the background
     */
    public CreatePlayers(Stage stage, Background background, Image backgroundImage) {
        this.stage = stage;
        this.background = background;
        this.backgroundImage = backgroundImage;
    }

    public static void setGame(SevenWonders game) {
        CreatePlayers.game = game;
    }


    /**
     * Creates the scene for creating player names.
     *
     * @return the created JavaFX scene
     */
    public Scene createPlayersScene() {

        logger.info("Creating createPlayersScene");

        // Create a return button
        Image cancelImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../cancelbutton.png")));
        ImageView cancelView = new ImageView(cancelImage);
        Button cancelButton = new Button("", cancelView);
        cancelButton.setBackground(null);
        cancelButton.setOnAction(e -> stage.setScene(new MainMenu(stage).createMainScene()));


        VBox root = new VBox(10);
        /*Label myLabel = new Label("CRÉATION JOUEURS");*/

        // Label
        Font font = Font.loadFont(getClass().getResourceAsStream("../PossumSaltareNF.ttf"), 50);
        Label titleLabel = new Label("VEUILLEZ ENTRER LE NOMBRE DE JOUEURS : ");
        titleLabel.setFont(font);
        titleLabel.setTextFill(Color.valueOf("#B18F31"));
        DropShadow dropShadow = new DropShadow();
        dropShadow.setColor(Color.web("#000000"));
        dropShadow.setRadius(5);
        dropShadow.setOffsetX(3);
        dropShadow.setOffsetY(3);
        titleLabel.setEffect(dropShadow);



        TextField numberTextField = new TextField();
        numberTextField.setMaxWidth(100);
        numberTextField.setMaxHeight(30);

        Image titleImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../createplayers.png")));
        ImageView titleView = new ImageView(titleImage);
        Image continueImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../continuebutton.png")));
        ImageView continueView = new ImageView(continueImage);
        Button continueButton = new Button("", continueView);
        continueButton.setBackground(null);
        continueButton.setOnAction(e -> {
            String numberStr = numberTextField.getText();
            try {
                numberOfPlayers = Integer.parseInt(numberStr);
                if (numberOfPlayers < 2 || numberOfPlayers > 7) {
                    throw new NumberFormatException();
                }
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
                GetPlayersName gpn = new GetPlayersName(stage, newBackground, newBackgroundImage, numberOfPlayers, game);
                Scene createPlayerScene = gpn.getPlayersNameScene();
                stage.setScene(createPlayerScene);
            } catch (NumberFormatException ex) {
                logger.error("Invalid number of players entered: {}", numberStr, ex);
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Attention");
                alert.setHeaderText(null);
                alert.setContentText("Veuillez entrer un nombre de joueurs valide (entre 2 et 7).");
                alert.showAndWait();
            }
        });

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(0, 0, 80, 0));
        root.setBackground(background);
        /*root.getChildren().addAll(titleLabel, cancelButton);*/
        root.getChildren().addAll(titleView, numberTextField, continueButton, cancelButton);

        logger.info("Created createPlayersScene successfully");


        return new Scene(root, backgroundImage.getWidth(), backgroundImage.getHeight());
    }


    /**
    * Resets the game by clearing the player list and setting the game instance to null.
    */
    private void resetGame() {
        game.getPlayers().clear();
        game = null;
    }



}