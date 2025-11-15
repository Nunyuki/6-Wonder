package interfaceGraphique;

import game.Player;
import game.SevenWonders;
import javafx.geometry.Insets;
import javafx.scene.shape.Rectangle;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.scene.control.Button;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Class representing the game's final scene.
 */
public class EndGame{
    private static BorderPane rootPane;
    private final Stage stage;
    private static Font font;
    private static Font fontBold;
    private static List<Player> players;

    /**
     * Creates a new instance of the EndGame class.
     *
     * @param game  The instance of the SevenWonders class representing the game.
     * @param stage The JavaFX stage representing the application window.
     */
    public EndGame(SevenWonders game, Stage stage){
        this.stage = stage;
        players = game.getPlayers();
    }

    /**
     * Creates the background for the end game scene.
     *
     * @return The background of the end game scene.
     */
    private Background createBackground() {
        Image backgroundImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../End_decor.jpg")));
        BackgroundImage backgroundImg = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                new BackgroundSize(1.0, 1.0, true, true, false, false)
        );
        return new Background(backgroundImg);
    }

    /**
     * Configures the stage properties for the end game scene.
     *
     * @param stage The JavaFX stage representing the application window.
     * @return The bounds of the screen where the stage is displayed.
     */
    private Rectangle2D configureStage(Stage stage) {
        stage.setTitle("Classement");

        Screen screen = Screen.getPrimary();
        Rectangle2D bounds = screen.getVisualBounds();
        stage.setX(bounds.getMinX());
        stage.setY(bounds.getMinY());
        stage.setWidth(bounds.getWidth());
        stage.setHeight(bounds.getHeight());
        stage.setFullScreen(true);

        return bounds;
    }

    /**
     * Creates a text node with the specified content, font, color, and position.
     *
     * @param content  The text content.
     * @param font     The font of the text.
     * @param color    The color of the text.
     * @param layoutX  The X-coordinate of the text layout.
     * @param layoutY  The Y-coordinate of the text layout.
     * @return The created text node.
     */
    private Text createText(String content, Font font, Color color, double layoutX, double layoutY) {
        Text text = new Text(content);
        text.setFont(font);
        text.setFill(color);
        text.setLayoutX(layoutX);
        text.setLayoutY(layoutY);
        return text;
    }

    /**
     * Loads the custom font used in the end game scene.
     */
    private void loadFont(){
        fontBold = Font.loadFont(getClass().getResourceAsStream("../ArnesonBoldItalic-4jnD.ttf"),25);
        font = Font.loadFont(getClass().getResourceAsStream("../ArnesonBoldItalic-4jnD.ttf"),12);
    }

    /**
     * Creates the main scene for the end game.
     *
     * @return The Scene object representing the end game scene.
     */
    public Scene mainScene(){
        Collections.sort(players);
        loadFont();
        Rectangle2D bounds = configureStage(stage);

        rootPane = new BorderPane();
        rootPane.setPadding(new Insets(10));
        rootPane.setBackground(createBackground());

        Rectangle rectangle = new Rectangle();
        rectangle.widthProperty().bind(rootPane.widthProperty());
        rectangle.heightProperty().bind(rootPane.heightProperty());
        rectangle.setFill(Color.rgb(0,0,0,0.2));
        rootPane.getChildren().add(0,rectangle);
        Scene scene = new Scene(rootPane, bounds.getWidth(), bounds.getHeight());

        Image frame_image = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../score_display.png")));
        ImageView frame = new ImageView(frame_image);
        frame.setFitHeight(rootPane.getHeight());
        frame.setFitWidth(rootPane.getWidth()/2);
        frame.setLayoutX(rootPane.getWidth()/2);

        double startY = frame.getFitHeight()*0.3;
        Text congratulate = createText("Félicitation au joueur "+players.get(0).getName()+" \npour avoir remporté la partie !!!", fontBold,Color.GOLD,rootPane.getWidth()/8,rootPane.getHeight());
        Text playerList = createText("Joueur",font,Color.DARKGREEN,rootPane.getWidth()/2+frame.getFitWidth()*0.25,startY);
        Text pvList = createText("PV accumulés",font,Color.DARKGREEN,rootPane.getWidth()/2+frame.getFitWidth()*0.35,startY);
        Text coinList = createText("Trésor/3", font, Color.DARKGREEN, rootPane.getWidth()/2+frame.getFitWidth()*0.48, startY);
        Text scientificList = createText("Scientifique", font, Color.DARKGREEN, rootPane.getWidth()/2+frame.getFitWidth()*0.58, startY);
        Text totalList = createText("Total", font, Color.DARKGREEN, rootPane.getWidth()/2+frame.getFitWidth()*0.69, startY);


        rootPane.getChildren().addAll(frame, congratulate, playerList, pvList, coinList,scientificList, totalList);
        String name;
        int victory;

        for(int i = 0; i<players.size(); i++){
            Player player = players.get(i);
            if(player.getName().length()>8){
                name = player.getName().substring(0,8);
            }
            else{
                name = player.getName();
            }
            Text playerName = createText(name, font, Color.DARKGREEN, rootPane.getWidth()/2+frame.getFitWidth()*0.25, startY+(i+2)*30);
            if(i==0){
                Image first_image = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../Golden_laurel_wreath.png")));
                ImageView first = new ImageView(first_image);
                first.setFitHeight(rootPane.getHeight()/3);
                first.setFitWidth(rootPane.getHeight()/3);
                first.setLayoutX(rootPane.getWidth()*0.1);
                first.setLayoutY(rootPane.getHeight()*0.1);
                Text playerOne = createText(name, fontBold, Color.GOLD, rootPane.getWidth()*0.15, rootPane.getHeight()*0.25);
                rootPane.getChildren().addAll(first,playerOne);
            }

            if(i==1){
                Image second_image = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../Flower_crown.png")));
                ImageView second = new ImageView(second_image);
                second.setFitHeight(rootPane.getHeight()/3);
                second.setFitWidth(rootPane.getHeight()/3);
                second.setLayoutX(rootPane.getWidth()*0.3);
                second.setLayoutY(rootPane.getHeight()*0.35);
                Text playerTwo = createText(name, fontBold, Color.DEEPPINK, rootPane.getWidth()*0.35, rootPane.getHeight()*0.5);
                rootPane.getChildren().addAll(second,playerTwo);
            }

            if(i==2){

                Image third_image = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../Laurel_wreath.png")));
                ImageView third = new ImageView(third_image);
                third.setFitHeight(rootPane.getHeight()/3);
                third.setFitWidth(rootPane.getHeight()/3);
                third.setLayoutX(rootPane.getWidth()*0.1);
                third.setLayoutY(rootPane.getHeight()*0.6);
                Text playerThree = createText(name, fontBold, Color.LIGHTGREEN, rootPane.getWidth()*0.15, rootPane.getHeight()*0.77);
                rootPane.getChildren().addAll(third,playerThree);


            }

            Text pv = createText(String.valueOf(player.getVictoryPoints()), font, Color.DARKGREEN, rootPane.getWidth()/2+frame.getFitWidth()*0.4, startY+(i+2)*30);
            Text coin = createText(String.valueOf(player.getCoins()/3), font, Color.DARKGREEN, rootPane.getWidth()/2+frame.getFitWidth()*0.51, startY+(i+2)*30);
            Text scientific = createText(String.valueOf(player.countScientificPoints()), font, Color.DARKGREEN, rootPane.getWidth()/2+frame.getFitWidth()*0.62, startY+(i+2)*30);

            victory = player.getVictoryPoints()+player.getCoins()/3+player.countScientificPoints();
            Text total = createText(String.valueOf(victory), font, Color.DARKGREEN, rootPane.getWidth()/2+frame.getFitWidth()*0.7, startY+(i+2)*30);
            rootPane.getChildren().addAll(playerName,pv,coin,scientific,total);
        }
        endGame();
        return scene;
    }

    /**
     * Handles the end of the game by displaying the exit button and handling the button action.
     */
    private void endGame(){
        Button end = new Button();
        end.setStyle("-fx-background-color: transparent;");
        Image exit_image = new Image(Objects.requireNonNull(getClass().getResourceAsStream("../exitbutton.png")));
        ImageView exit = new ImageView(exit_image);
        exit.setFitWidth(150);
        exit.setFitHeight(100);
        end.setGraphic(exit);

        end.setLayoutX(rootPane.getWidth()-100);
        end.setLayoutY(rootPane.getHeight()-75);
        end.setOnAction(event -> System.exit(0));
        rootPane.getChildren().addAll(end,exit);
    }
}