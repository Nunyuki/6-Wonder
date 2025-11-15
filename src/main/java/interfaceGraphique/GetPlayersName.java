package interfaceGraphique;

import game.Age;
import game.Initialization;
import game.Player;
import game.SevenWonders;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


/**
 * The GetPlayersName class represents the scene for getting player names.
 */
public class GetPlayersName {

    private final Stage stage;
    private final Background background;
    private final Image backgroundImage;
    private final int numberOfPlayers;
    private static SevenWonders game;
    private final List<String> playerNames;
    private Label messageLabel; // Label pour afficher les messages

    
    /**
     * Constructs a GetPlayersName object with the specified parameters.
     *
     * @param stage            the JavaFX stage
     * @param background       the background of the scene
     * @param backgroundImage the background image of the scene
     * @param numberOfPlayers  the number of players
     * @param game             the game instance
     */
    public GetPlayersName(Stage stage, Background background, Image backgroundImage, int numberOfPlayers, SevenWonders game) {
        this.stage = stage;
        this.background = background;
        this.backgroundImage = backgroundImage;
        this.playerNames = new ArrayList<>();
        this.numberOfPlayers = numberOfPlayers;
        GetPlayersName.game = game;
    }

     /**
     * Creates the scene for getting player names.
     *
     * @return the scene for getting player names
     */
    public Scene getPlayersNameScene() {

        VBox root = new VBox(10);
        root.setAlignment(Pos.CENTER_LEFT);

        VBox root2 = new VBox(10);
        root2.setAlignment(Pos.CENTER_RIGHT);

        VBox root3 = new VBox(10);
        root3.setAlignment(Pos.BOTTOM_CENTER);
        root3.setPadding(new Insets(0, 0, 40, 0));

        for (int i = 1; i <= numberOfPlayers; i++) {
            Image playerImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../player" + i + ".png")));
            ImageView playerView = new ImageView(playerImage);

            TextField nameTextField = new TextField();
            nameTextField.setMaxWidth(100);
            nameTextField.setMaxHeight(30);
            Image continueImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../continuesmallerbutton.png")));
            ImageView continueView = new ImageView(continueImage);
            Button continueButton = new Button("", continueView);
            continueButton.setBackground(null);
            continueButton.setOnAction(e -> {
                String playerName = nameTextField.getText();
                if (!playerName.isEmpty()) {
                    if (playerExists(playerName)) {
                        Alert alert = new Alert(Alert.AlertType.WARNING);
                        alert.setTitle("Attention");
                        alert.setHeaderText(null);
                        alert.setContentText("Ce nom est déjà utilisé.");
                        alert.showAndWait();
                    } else {
                        playerNames.add(playerName);
                        nameTextField.setDisable(true);
                        continueButton.setDisable(true);
                        game.addPlayer(playerName); // Ajout du joueur au jeu
                        messageLabel = new Label();
                        messageLabel.setText("Joueur " + playerName + " enregistré !");
                    }
                } else {
                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setTitle("Attention");
                    alert.setHeaderText(null);
                    alert.setContentText("Veuillez entrer un nom.");
                    alert.showAndWait();
                }
            });
            if (i%2 != 0) {
                root.getChildren().addAll(playerView, nameTextField, continueButton);
            }
            else {
                root2.getChildren().addAll(playerView, nameTextField, continueButton);
            }
        }


        Image playImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../playbutton.png")));
        ImageView playView = new ImageView(playImage);
        Button playButton = new Button("", playView);
        playButton.setBackground(null);

        playButton.setOnAction(e -> {
            gameInitialization();
            if (playerNames.size() == numberOfPlayers) {
                SevenWondersGUI gameInstance = new SevenWondersGUI(stage, GetPlayersName.game);
                Scene gameScene = gameInstance.mainScene();
                stage.setScene(gameScene);
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Attention");
                alert.setHeaderText(null);
                alert.setContentText("Veuillez entrer les noms de tous les joueurs.");
                alert.showAndWait();
            }
        });

        Image cancelImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../cancelbutton.png")));
        ImageView cancelView = new ImageView(cancelImage);
        Button cancelButton = new Button("", cancelView);
        cancelButton.setBackground(null);
        cancelButton.setOnAction(e -> {
            resetGame();
            /*stage.setScene(new MainMenu(stage).createMainScene());*/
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
        });

        root3.getChildren().addAll(playButton, cancelButton);
        HBox hbox = new HBox();
        hbox.getChildren().addAll(root, root3, root2);
        hbox.setAlignment(Pos.CENTER); // Alignement horizontal des VBOX
        hbox.setBackground(background);

        return new Scene(hbox, backgroundImage.getWidth(), backgroundImage.getHeight());
    }

    /**
    * Initializes the game with the first player and cards for the first age.
    */ 
    private static void gameInitialization() {
        game.setCurrentPlayer(game.getPlayers().get(0));
        game.setAge(new Age(1, Initialization.createCardAge1(game.getPlayers().size()),1));
        game.distributeCards();
    }


    /**
    * Checks if a player with the given name already exists in the game.
    *
    * @param name the name of the player
    * @return true if a player with the given name exists, false otherwise
    */
    private static boolean playerExists(String name) {
        for (Player player : game.getPlayers()) {
            if (player.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /**
    * Resets the game by clearing the player list and setting the game instance to null.
    */
    private void resetGame() {
        game.getPlayers().clear();
        game = null;
    }
}