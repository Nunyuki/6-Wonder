package interfaceGraphique;

import game.Conflict;
import game.Player;
import game.SevenWonders;
import game.card.Card;
import game.card.CardEnum;
import game.resource.Production;
import game.resource.ResourceEnum;
import game.reward.Reward;
import game.reward.RewardInterface;
import game.reward.ScientificReward;
import game.wonder.Wonder;
import game.wonder.WonderStage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Popup;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class SevenWondersGUI {

    private static final Logger logger = LoggerFactory.getLogger(SevenWondersGUI.class);


    private static BorderPane rootPane;
    private static VBox leftPlayerInfo;
    private static VBox rightPlayerInfo;
    private static HBox bottomCards;
    private static HBox centerInfo;
    private static HBox topListPlayers;
    static SevenWonders game;

    private static int age = 1;
    private static Font font;
    private static Font fontBold;
    private static Font fontBoldTitle;
    private static CardCreator cardCreator;

    private static Player leftPlayer;
    private static Player rightPlayer;

    private static int nbTurns = 1;
    private static Stage stage;

     /**
     * Retrieves the left player.
     *
     * @return the left player
     */
    public static Player getLeftPlayer() {
        return leftPlayer;
    }

    /**
     * Sets the left player.
     *
     * @param leftPlayer the left player to set
     */
    public static void setLeftPlayer(Player leftPlayer) {
        SevenWondersGUI.leftPlayer = leftPlayer;
    }

    /**
     * Sets the right player.
     *
     * @param rightPlayer the right player to set
     */
    public static void setRightPlayer(Player rightPlayer) {
        SevenWondersGUI.rightPlayer = rightPlayer;
    }

    /**
     * Changes the turn in the game.
     */
    public static void changeTurn() {
        logger.info("Changing turn");
        game.setCurrentPlayer(getLeftPlayer());
        Player p = game.getCurrentPlayer();
        setLeftPlayer(game.getLeftNeighbor(p));
        setRightPlayer(game.getRightNeighbor(p));
        if (nbTurns % game.getPlayers().size() == 0) {
            game.switchHands();
        }
        nbTurns++;
        if (nbTurns == 6 * game.getPlayers().size() + 1) {
            List<Conflict> conflicts = game.battle();
            showBattleResult(conflicts);
            game.changeAge();
            if(age<3){
                age++;
                nbTurns = 1;
                game.resetAllHands();
                game.distributeCards();
            }
        }
        displayGame();
    }

    private static void showBattleResult(List<Conflict> conflicts) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Batailles");
        alert.setHeaderText(null);
        VBox results = new VBox();
        for(Conflict c : conflicts){
            Label result = new Label();
            if(c.isDraw()){
                result.setText("Égalité entre les joueurs : " + c.getWinner().getName() + " et " + c.getLoser().getName());
            }else{
                result.setText(c.getWinner().getName() +" a gagné la bataille ! Il remporte " + c.getReward() +
                        " point(s) de victoire\n"+c.getLoser().getName()+ " a perdu la bataille... Il perd 1 point de victoire");
            }
            results.getChildren().add(result);
        }
        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.setContent(results);
        alert.showAndWait();
    }

    public static void endGame() {
        EndGame endScreen = new EndGame(game,stage);
        Scene scene = endScreen.mainScene();
        stage.setScene(scene);
    }

    /**
    * Initializes the GUI for the Seven Wonders game.
    * @param stage the primary stage
    * @param g     the game.SevenWonders game
    */
    public SevenWondersGUI (Stage stage, SevenWonders g){
        game = g;
        SevenWondersGUI.stage = stage;
        cardCreator = new CardCreator();
        rootPane = new BorderPane();
        leftPlayerInfo = new VBox();
        rightPlayerInfo = new VBox();
        bottomCards = new HBox();
        centerInfo = new HBox();
        topListPlayers = new HBox();
        SevenWondersGUI.stage.setTitle("Seven Wonders");

        //Download Font
        Font.loadFont(getClass().getResourceAsStream("../Arneson-g3w6.ttf"), 45);
        // Create a Font object with the downloaded font family and size
        font = Font.font("Arneson", 11);

        Font.loadFont(getClass().getResourceAsStream("../ArnesonBold-oEvz.ttf"), 45);
        // Create a Font object with the downloaded font family and size
        fontBold = Font.font("Arneson Bold", 16);
        fontBoldTitle = Font.font("Arneson Bold", 40);

        // Mise en forme des composants
        rootPane.setPadding(new Insets(10));
        leftPlayerInfo.setSpacing(10);
        rightPlayerInfo.setSpacing(10);
        bottomCards.setSpacing(30);
        topListPlayers.setSpacing(20);
        centerInfo.setSpacing(10);
        //Background
        rootPane.setStyle("-fx-background-color: #b28f56;");
        leftPlayer = game.getLeftNeighbor(game.getCurrentPlayer());
        rightPlayer = game.getRightNeighbor(game.getCurrentPlayer());
    }

    public Scene mainScene() {
        displayGame();
        // Ajout des composants au rootPane
        rootPane.setLeft(leftPlayerInfo);
        rootPane.setRight(rightPlayerInfo);
        rootPane.setBottom(bottomCards);
        rootPane.setCenter(centerInfo);
        rootPane.setTop(topListPlayers);
        ScrollPane scrollPane = new ScrollPane(rootPane);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setMaxHeight(Double.MAX_VALUE); // Définit une hauteur maximale pour activer le défilement
        // Affichage de la scène
        return new Scene(scrollPane, 1366, 768);
    }

    private static void displayGame() {
        resetDisplayGame();
        // Joueur de gauche
        showNeighborStats(leftPlayer, leftPlayerInfo,true);
        // Joueur de droite
        showNeighborStats(rightPlayer,rightPlayerInfo,false);

        // Cartes du joueur courant
        for(Card c : game.getCurrentPlayer().getHand().getHand()){
            StackPane card = cardCreator.createCard(c,game.getCurrentPlayer());
            bottomCards.getChildren().add(card);
        }
        bottomCards.setAlignment(Pos.CENTER);


        //Ressources nécessaires aux étapes de la game.wonder.Wonder
        showWonderResources(game.getCurrentPlayer(), centerInfo);

        //game.wonder.Wonder du joueur courant
        VBox playerWonder = new VBox();
        playerWonder.setSpacing(10);
        Label player = new Label("Tour de "+game.getCurrentPlayer().getName());
        player.setFont(fontBoldTitle);

        Wonder wonder = game.getCurrentPlayer().getWonder();
        ImageView wonderImageView = new ImageView(wonder.getImg());
        wonderImageView.setFitWidth(600);
        wonderImageView.setFitHeight(300);

        Popup cardsPlayed = createPopupCardsPlayed(game.getCurrentPlayer());
        Button myCards = new Button("Mes cartes");
        myCards.setOnMouseEntered(event -> cardsPlayed.show(playerWonder, event.getScreenX(), event.getScreenY()));
        myCards.setOnMouseExited(event -> cardsPlayed.hide());

        playerWonder.getChildren().addAll(player,wonderImageView,myCards);
        playerWonder.setAlignment(Pos.CENTER);
        centerInfo.getChildren().add(playerWonder);
        centerInfo.setAlignment(Pos.CENTER);

        //Ressources du joueur courant
        showCurrentPlayerResources(game.getCurrentPlayer(),centerInfo);

        //Liste des joueurs top
        for(Player p : game.getPlayers()){
            if(p != leftPlayer && p != rightPlayer && p != game.getCurrentPlayer()){
                topListPlayers.getChildren().add(showOtherPlayerStats(p));
            }
        }
        topListPlayers.setAlignment(Pos.CENTER);
    }

    private static Popup createPopupCardsPlayed(Player currentPlayer) {
        Popup popup = new Popup();
        VBox cardsLabel = new VBox();
        if(currentPlayer.getPlayedCards().size() == 0){
            Label noCards = new Label("Aucune carte n'a été jouée");
            popup.getContent().add(noCards);
            return  popup;
        }
        for(CardEnum c : currentPlayer.getPlayedCards()){
            Label cardLabel = new Label(c.getDisplayName());
            switch (c.getColor()){
                case BROWN -> cardLabel.setTextFill(Color.BROWN);
                case GREEN -> cardLabel.setTextFill(Color.GREEN);
                case YELLOW -> cardLabel.setTextFill(Color.YELLOW);
                case RED -> cardLabel.setTextFill(Color.RED);
                case BLUE -> cardLabel.setTextFill(Color.BLUE);
                case GREY -> cardLabel.setTextFill(Color.GREY);
                case PURPLE -> cardLabel.setTextFill(Color.PURPLE);
            }
            cardsLabel.getChildren().add(cardLabel);
        }
        cardsLabel.setBackground(Background.fill(Color.WHITESMOKE));
        popup.getContent().add(cardsLabel);
        return popup;
    }

    private static void resetDisplayGame() {
        leftPlayerInfo.getChildren().clear();
        rightPlayerInfo.getChildren().clear();
        bottomCards.getChildren().clear();
        centerInfo.getChildren().clear();
        topListPlayers.getChildren().clear();
    }

    private static HBox showOtherPlayerStats(Player p) {
        Label name = new Label(p.getName());
        name.setFont(fontBold);
        HBox stats = new HBox(name);
        for(Reward r : Reward.values()){
            ImageView resourceImg = new ImageView(r.getImage());
            resourceImg.setFitHeight(50);
            resourceImg.setFitWidth(50);
            Label qty = new Label();
            switch (r){
                case COIN -> qty = new Label(Integer.toString(p.getCoins()));
                case VICTORY_POINT ->  qty = new Label(Integer.toString(p.getVictoryPoints()));
                case SHIELD -> qty = new Label(Integer.toString(p.getShields()));

            }
            HBox rewards = new HBox(resourceImg, qty);
            rewards.setAlignment(Pos.CENTER);
            stats.getChildren().add(rewards);
        }
        return stats;
    }

    private static void showCurrentPlayerResources(Player currentPlayer, HBox box) {
        Label resourcesLabel = new Label("Vos ressources : ");
        resourcesLabel.setFont(fontBold);
        VBox resources = new VBox(resourcesLabel);
        for (ResourceEnum r : ResourceEnum.values()) {
            ImageView resourceImg = new ImageView(r.getImage());
            resourceImg.setFitHeight(50);
            resourceImg.setFitWidth(50);
            Label qty = new Label(Integer.toString(currentPlayer.getResourceQuantity(r)));
            HBox tmp = new HBox(resourceImg, qty);
            tmp.setAlignment(Pos.CENTER_LEFT);
            tmp.setSpacing(10);
            resources.getChildren().add(tmp);
        }
        Label rewardsLabel = new Label("Vos récompenses : ");
        rewardsLabel.setFont(fontBold);
        resources.getChildren().add(rewardsLabel);
        HBox rewards = new HBox();
        for (Reward r : Reward.values()) {
            ImageView resourceImg = new ImageView(r.getImage());
            resourceImg.setFitHeight(50);
            resourceImg.setFitWidth(50);
            Label qty = new Label();
            switch (r) {
                case COIN -> qty = new Label(Integer.toString(currentPlayer.getCoins()));
                case VICTORY_POINT -> qty = new Label(Integer.toString(currentPlayer.getVictoryPoints()));
                case SHIELD -> qty = new Label(Integer.toString(currentPlayer.getShields()));

            }
            rewards.getChildren().addAll(resourceImg, qty);
            rewards.setAlignment(Pos.CENTER_LEFT);
            rewards.setSpacing(10);
        }
        Label scientificRewardsLabel = new Label("Vos emblèmes scientifiques : ");
        scientificRewardsLabel.setFont(fontBold);
        HBox scientificRewards = new HBox();
        scientificRewards.setAlignment(Pos.CENTER_LEFT);
        for (ScientificReward r : ScientificReward.values()) {
            ImageView resourceImg = new ImageView(r.getImage());
            resourceImg.setFitHeight(50);
            resourceImg.setFitWidth(50);
            Label qty = new Label();
            switch (r) {
                case COMPASS -> qty = new Label(Integer.toString(currentPlayer.getScientificRewards().get(ScientificReward.COMPASS)));
                case COG -> qty = new Label(Integer.toString(currentPlayer.getScientificRewards().get(ScientificReward.COG)));
                case TABLET -> qty = new Label(Integer.toString(currentPlayer.getScientificRewards().get(ScientificReward.TABLET)));

            }
            scientificRewards.getChildren().addAll(resourceImg,qty);
        }
        resources.getChildren().addAll(rewards, scientificRewardsLabel,scientificRewards);
        resources.setAlignment(Pos.TOP_LEFT);
        box.getChildren().add(resources);
    }

    private static void showWonderResources(Player currentPlayer, HBox box) {
        //Label wonderName = new Label(currentPlayer.getWonder().getName());
        //wonderName.setFont(fontBold);
        //Tour + age
        Label turn = new Label("Age : " + game.getAge().getNum());
        turn.setFont(fontBold);
        Label stage = new Label("Étapes de votre merveille :");
        stage.setFont(fontBold);
        Label stage1 = new Label("Étape 1 :");
        stage1.setFont(fontBold);
        Label stage2 = new Label("Étape 2 :");
        stage2.setFont(fontBold);
        Label stage3 = new Label("Étape 3 :");
        stage3.setFont(fontBold);
        HBox stage1Resources = showStageResources(currentPlayer.getWonder().getStages().get(0));
        HBox stage2Resources = showStageResources(currentPlayer.getWonder().getStages().get(1));
        HBox stage3Resources = showStageResources(currentPlayer.getWonder().getStages().get(2));
        stage.setFont(fontBold);
        Label stage1RewardsLabel = new Label("Étape 1 récompenses :");
        stage1RewardsLabel.setFont(fontBold);
        Label stage2RewardsLabel = new Label("Étape 2 récompenses :");
        stage2RewardsLabel.setFont(fontBold);
        Label stage3RewardsLabel = new Label("Étape 3 récompenses :");
        stage3RewardsLabel.setFont(fontBold);
        HBox stage1Rewards = showStageReward(currentPlayer.getWonder().getStages().get(0));
        HBox stage2Rewards= showStageReward(currentPlayer.getWonder().getStages().get(1));
        HBox stage3Rewards= showStageReward(currentPlayer.getWonder().getStages().get(2));
        VBox wonderInfo = new VBox(turn,stage, stage1,stage1Resources,stage2, stage2Resources,stage3,stage3Resources, stage1RewardsLabel,stage1Rewards, stage2RewardsLabel,stage2Rewards,stage3RewardsLabel,stage3Rewards);
        wonderInfo.setPrefWidth(150);
        box.getChildren().add(wonderInfo);
    }

    private static HBox showStageReward(WonderStage wonderStage) {
        HBox resources = new HBox();
        for(RewardInterface<Reward> reward : wonderStage.getAdvantages()){
            ImageView resourceImg = new ImageView(reward.getImage());
            resourceImg.setFitWidth(50);
            resourceImg.setFitHeight(50);
            Label resourceQty = new Label(Integer.toString(reward.getQuantity()));
            resources.getChildren().addAll(resourceImg,resourceQty);
        }
        resources.setAlignment(Pos.CENTER_LEFT);
        resources.setSpacing(10);
        return resources;
    }

    private static HBox showStageResources(WonderStage wonderStage) {
        HBox resources = new HBox();
        if(wonderStage.isBuilt()){
            Label built = new Label("Étape construite");
            built.setFont(fontBold);
            resources.getChildren().add(built);
            return  resources;
        }
        for(Production production : wonderStage.getCost()){
            ImageView resourceImg = new ImageView(production.getResource().getImage());
            resourceImg.setFitWidth(50);
            resourceImg.setFitHeight(50);
            Label resourceQty = new Label(Integer.toString(production.getQuantity()));
            resources.getChildren().addAll(resourceImg,resourceQty);
        }
        resources.setAlignment(Pos.CENTER_LEFT);
        resources.setSpacing(10);
        return resources;
    }

    private static void showNeighborStats(Player p, VBox box, boolean isLeft){
        Label playerLabel = new Label(p.getName());
        Label resources = new Label("Ressources :");
        playerLabel.setFont(fontBold);
        resources.setFont(fontBold);

        //Affichage des ressources
        HBox resources1 =new HBox();
        HBox resources2 =new HBox();
        int cptResource = 0;
        for(ResourceEnum r : ResourceEnum.values()){
            ImageView resourceImg = new ImageView(r.getImage());
            resourceImg.setFitHeight(50);
            resourceImg.setFitWidth(50);
            Label qty = new Label(Integer.toString(p.getResourceQuantity(r)));
            HBox tmp = new HBox(resourceImg,qty);
            if(isLeft){
                tmp.setAlignment(Pos.CENTER_LEFT);
                resources1.setAlignment(Pos.CENTER_LEFT);
                resources2.setAlignment(Pos.CENTER_LEFT);
            }else{
                tmp.setAlignment(Pos.CENTER_RIGHT);
                resources1.setAlignment(Pos.CENTER_RIGHT);
                resources2.setAlignment(Pos.CENTER_RIGHT);
            }
            tmp.setSpacing(10);
            if(cptResource < 4) {
                resources1.getChildren().add(tmp);
                cptResource++;
            }else{
                resources2.getChildren().add(tmp);
            }

        }
        box.getChildren().addAll(playerLabel, resources,resources1,resources2);
        //Affichage des récompenses
        HBox rewards = new HBox();
        for(Reward r : Reward.values()){
            ImageView resourceImg = new ImageView(r.getImage());
            resourceImg.setFitHeight(50);
            resourceImg.setFitWidth(50);
            Label qty = new Label();
            switch (r){
                case COIN -> qty = new Label(Integer.toString(p.getCoins()));
                case VICTORY_POINT ->  qty = new Label(Integer.toString(p.getVictoryPoints()));
                case SHIELD -> qty = new Label(Integer.toString(p.getShields()));

            }
            HBox tmp = new HBox(resourceImg,qty);
            if(isLeft){
                tmp.setAlignment(Pos.CENTER_LEFT);
                rewards.setAlignment(Pos.CENTER_LEFT);
            }else{
                tmp.setAlignment(Pos.CENTER_RIGHT);
                rewards.setAlignment(Pos.CENTER_RIGHT);
            }
            tmp.setSpacing(10);

            rewards.getChildren().add(tmp);
        }
        Label rewardsLabel = new Label("Récompenses :");
        rewardsLabel.setFont(fontBold);
        box.getChildren().addAll(rewardsLabel,rewards);

        //Affichage des emblèmes scientifiques
        HBox scientificRewards = new HBox();
        for(ScientificReward r : ScientificReward.values()){
            ImageView resourceImg = new ImageView(r.getImage());
            resourceImg.setFitHeight(50);
            resourceImg.setFitWidth(50);
            Label qty = new Label();
            switch (r){
                case COMPASS -> qty = new Label(Integer.toString(p.getScientificRewards().get(ScientificReward.COMPASS)));
                case COG ->  qty = new Label(Integer.toString(p.getScientificRewards().get(ScientificReward.COG)));
                case TABLET -> qty = new Label(Integer.toString(p.getScientificRewards().get(ScientificReward.TABLET)));

            }
            HBox tmp = new HBox(resourceImg,qty);
            if(isLeft){
                tmp.setAlignment(Pos.CENTER_LEFT);
                scientificRewards.setAlignment(Pos.CENTER_LEFT);
            }else{
                tmp.setAlignment(Pos.CENTER_RIGHT);
                scientificRewards.setAlignment(Pos.CENTER_RIGHT);
            }
            tmp.setSpacing(10);
            scientificRewards.getChildren().add(tmp);
        }
        Label scientificLabel = new Label("Emblèmes scientifiques :");
        scientificLabel.setFont(fontBold);
        box.getChildren().addAll(scientificLabel, scientificRewards);

        //Affichage du nombre de cartes
        Label cards = new Label("Nombre de cartes :");
        cards.setFont(fontBold);
        int brownLeft = 0;
        int blueLeft = 0;
        int greenLeft = 0;
        int greyLeft = 0;
        int yellowLeft = 0;
        int purpleLeft = 0;
        int redLeft =0;
        for(CardEnum c : p.getPlayedCards()){
            switch (c.getColor()){
                case BROWN -> brownLeft++;
                case YELLOW -> yellowLeft++;
                case GREEN ->  greenLeft++;
                case RED ->  redLeft++;
                case BLUE -> blueLeft++;
                case GREY -> greyLeft++;
                case PURPLE -> purpleLeft++;
            }
        }

        // ------- Cards1 --------
        //BROWN
        Image brown = new Image("brown.png");
        ImageView brownImageView = new ImageView(brown);
        brownImageView.setFitWidth(50);
        brownImageView.setFitHeight(50);
        Label brownLabel = new Label(Integer.toString(brownLeft));
        brownLabel.setFont(font);
        //GREY
        Image grey = new Image("grey.png");
        ImageView greyImageView = new ImageView(grey);
        greyImageView.setFitWidth(50);
        greyImageView.setFitHeight(50);
        Label greyLabel = new Label(Integer.toString(greyLeft));
        greyLabel.setFont(font);
        //RED
        Image red = new Image("red.png");
        ImageView redImageView = new ImageView(red);
        redImageView.setFitWidth(50);
        redImageView.setFitHeight(50);
        Label redLabel = new Label(Integer.toString(redLeft));
        redLabel.setFont(font);
        //BLUE
        Image blue = new Image("blue.png");
        ImageView blueImageView = new ImageView(blue);
        blueImageView.setFitWidth(50);
        blueImageView.setFitHeight(50);
        Label blueLabel = new Label(Integer.toString(blueLeft));
        blueLabel.setFont(font);

        HBox cards1 = new HBox(brownImageView, brownLabel,greyImageView,greyLabel,redImageView,redLabel,blueImageView,blueLabel);
        if(isLeft){
            cards1.setAlignment(Pos.CENTER_LEFT);
        }else{
            cards1.setAlignment(Pos.CENTER_RIGHT);
        }
        // ------- Cards1 --------

        // ------- Cards2 --------
        //GREEN
        Image green = new Image("green.png");
        ImageView greenImageView = new ImageView(green);
        greenImageView.setFitWidth(50);
        greenImageView.setFitHeight(50);
        Label greenLabel = new Label(Integer.toString(greenLeft));
        greenLabel.setFont(font);

        //YELLOW
        Image yellow = new Image("yellow.png");
        ImageView yellowImageView = new ImageView(yellow);
        yellowImageView.setFitWidth(50);
        yellowImageView.setFitHeight(50);
        Label yellowLabel = new Label(Integer.toString(yellowLeft));
        yellowLabel.setFont(font);

        //PURPLE
        Image purple = new Image("purple.png");
        ImageView purpleImageView = new ImageView(purple);
        purpleImageView.setFitWidth(50);
        purpleImageView.setFitHeight(50);
        Label purpleLabel = new Label(Integer.toString(purpleLeft));
        purpleLabel.setFont(font);

        HBox cards2 = new HBox(greenImageView,greenLabel,yellowImageView,yellowLabel,purpleImageView,purpleLabel);
        if(isLeft){
            cards2.setAlignment(Pos.CENTER_LEFT);
        }else{
            cards2.setAlignment(Pos.CENTER_RIGHT);
        }
        // ------- Cards2 --------
        box.getChildren().addAll(cards,cards1,cards2);
        if(isLeft){
            box.setAlignment(Pos.TOP_LEFT);
        }else{
            box.setAlignment(Pos.TOP_RIGHT);
        }
    }
}
