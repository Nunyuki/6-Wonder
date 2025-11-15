package interfaceGraphique;

import game.Player;
import game.Side;
import game.card.Card;
import game.card.CardColor;
import game.card.CardEnum;
import game.resource.Production;
import game.resource.ResourceEnum;
import game.reward.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.InnerShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Popup;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;


public class CardCreator extends Application {

    private static final Logger logger = LoggerFactory.getLogger(CardCreator.class);

    /**
     * Application entry point.
     *
     * @param primaryStage the primary stage for this application
     */
    @Override
    public void start(Stage primaryStage) {
        logger.info("Starting interfaceGraphique.CardCreator application");

        Player p = new Player("Leo");
        // Create card BROWN
        List<Production> costPalace2 = new ArrayList<>();
        costPalace2.add(new Production(ResourceEnum.CLAY,1));
        costPalace2.add(new Production(ResourceEnum.LOOM,1));
        costPalace2.add(new Production(ResourceEnum.ORE,1));
        costPalace2.add(new Production(ResourceEnum.PAPYRUS,1));
        costPalace2.add(new Production(ResourceEnum.WOOD,1));
        costPalace2.add(new Production(ResourceEnum.GLASS,1));
        costPalace2.add(new Production(ResourceEnum.STONE,1));
        Card palace2 = new Card(CardEnum.PALACE, new ClassicReward(Reward.VICTORY_POINT,8), costPalace2,false, null, null);
        StackPane card1 = createCard(palace2,p);

        //Create card GREY
        Card glassworks = new Card(CardEnum.GLASSWORKS, new Production(ResourceEnum.GLASS,1), null,false, null, null);
        StackPane card3 = createCard(glassworks,p);

        //Create game.card.Card RED
        List<Production> costStockade = new ArrayList<>();
        costStockade.add(new Production(ResourceEnum.WOOD,1));
        Card stockade = new Card(CardEnum.STOCKADE, new ClassicReward(Reward.SHIELD,1),costStockade,false, null, null);
        StackPane card4 = createCard(stockade,p);

        //Create card GREEN
        List<CardEnum> apothecaryFreeCards = new ArrayList<>();
        apothecaryFreeCards.add(CardEnum.STABLES);
        apothecaryFreeCards.add(CardEnum.DISPENSARY);
        List<Production> costApothecary = new ArrayList<>();
        costApothecary.add(new Production(ResourceEnum.LOOM,1));
        Card apothecary = new Card(CardEnum.APOTHECARY, ScientificReward.COMPASS,costApothecary,false, apothecaryFreeCards, null);
        StackPane card5 = createCard(apothecary,p);

        //Create card YELLOW
        List<CardEnum> eastTradingFreeCards = new ArrayList<>();
        eastTradingFreeCards.add(CardEnum.FORUM);
        Card eastTrading = new Card(CardEnum.EAST_TRADING_POST, new ClassicReward(Reward.COIN, 4), null, false, eastTradingFreeCards, null);
        StackPane card6 = createCard(eastTrading,p);

        //Create card PURPLE
        List<Production> costStrat = new ArrayList<>();
        costStrat.add(new Production(ResourceEnum.ORE,2));
        costStrat.add(new Production(ResourceEnum.STONE,1));
        costStrat.add(new Production(ResourceEnum.LOOM,1));
        List<CardColor> impactedStrat = new ArrayList<>();
        impactedStrat.add(CardColor.RED);
        impactedStrat.add(CardColor.YELLOW);
        Card strategist = new Card(CardEnum.STRATEGISTS_GUILD, new ComplexReward(new ConditionReward(Reward.VICTORY_POINT,impactedStrat, Side.RIGHT),1),costStrat,false, null, null);
        StackPane card7 = createCard(strategist,p);

        //Create card multiple reward
        List<Production> costFortifications = new ArrayList<>();
        costFortifications.add(new Production(ResourceEnum.STONE,1));
        costFortifications.add(new Production(ResourceEnum.ORE,3));
        Card fortifications = new Card(CardEnum.FORTIFICATIONS, new ClassicReward(Reward.SHIELD,3),costFortifications,false, null, CardEnum.WALLS);
        StackPane card8 = createCard(fortifications,p);

        // Create a HBox to hold the cards
        HBox hbox = new HBox(card1, card3, card4, card5, card6, card7, card8);
        hbox.setSpacing(20);
        hbox.setPadding(new Insets(20));

        // Create the Scene with the HBox as the root and set it on the Stage
        Scene scene = new Scene(hbox);
        primaryStage.setScene(scene);
        primaryStage.setTitle("game.card.Card Creator");
        primaryStage.show();
    }


    /**
     * Creates a card stack pane for a given card and player.
     *
     * @param c      the card
     * @param player the player
     * @return the stack pane representing the card
     */
    public StackPane createCard(Card c, Player player) {

        logger.debug("Creating card stack pane for card: {}", c);


        //--------- Create Image ------------
        ImageView imageView1 = new ImageView(c.getCard().getImage());
        double fitWidth = 200;
        double fitHeight = 250;
        imageView1.setFitWidth(fitWidth);
        imageView1.setFitHeight(fitHeight);
        // Create a Rectangle with rounded corners
        Rectangle clipRect = new Rectangle(fitWidth, fitHeight);
        clipRect.setArcHeight(10);
        clipRect.setArcWidth(10);

        // Set the Rectangle as the clip for the ImageView
        imageView1.setClip(clipRect);

        // game.card.Card Title
        Text cardName = new Text(c.getCard().getDisplayName());
        // Create a Font object with the desired font family and size
        Font.loadFont(getClass().getResourceAsStream("../ArnesonBold-oEvz.ttf"), 45);
        // Create a Font object with the downloaded font family and size
        Font fontBold = Font.font("Arneson Bold", 20);

        Font.loadFont(getClass().getResourceAsStream("../Arneson-g3w6.ttf"), 45);
        // Create a Font object with the downloaded font family and size
        Font font = Font.font("Arneson", 12);

        // Set the font of the Label
        cardName.setFont(fontBold);

        VBox card = new VBox(cardName);
        card.prefHeight(150);

        //Rewards
        HBox reward = new HBox();
        if(c.getAdvantages() instanceof ComplexReward){
            ImageView viewReward = new ImageView(c.getAdvantages().getImage());
            viewReward.setFitWidth(40);
            viewReward.setFitHeight(40);
            Label quantity = new Label("x"+c.getAdvantagesQuantity());
            quantity.setFont(font);
            reward.getChildren().addAll(quantity, viewReward);
        }else{
            if(c.getAdvantages().getReward() == Reward.COIN || c.getAdvantages().getReward() == Reward.VICTORY_POINT){
                ImageView viewReward = new ImageView(c.getAdvantages().getImage());
                viewReward.setFitWidth(40);
                viewReward.setFitHeight(40);
                Label quantity = new Label("x"+c.getAdvantagesQuantity());
                quantity.setFont(font);
                reward.getChildren().addAll(quantity,viewReward);
            }
            else{
                for(int i=0;i< c.getAdvantagesQuantity(); i++){
                    ImageView viewReward = new ImageView((c.getAdvantages().getImage()));
                    viewReward.setFitWidth(40);
                    viewReward.setFitHeight(40);
                    reward.getChildren().addAll(viewReward);
                }
            }
        }
        reward.setAlignment(Pos.CENTER);
        card.getChildren().add(reward);


        //--------Create Popup -----------------
        Popup popup = createCardPopup(c);

        card.setAlignment(Pos.TOP_CENTER);
        card.setSpacing(10);
        VBox v = new VBox(imageView1);
        v.setStyle("-fx-border-radius: 0 0 10 10");
        StackPane stackPane = new StackPane(v);
        // Create an InnerShadow effect
        InnerShadow innerShadow = new InnerShadow();
        innerShadow.setColor(Color.BLACK);
        innerShadow.setRadius(5);
        innerShadow.setChoke(0.8);
        innerShadow.setWidth(10);
        innerShadow.setHeight(10);

        // Apply the InnerShadow effect to the VBox
        stackPane.setEffect(innerShadow);

        //Cost
        if(c.getCost_coins() || c.getCost()!= null){
            VBox rec = new VBox();
            // Create a DropShadow effect
            DropShadow dropShadow = new DropShadow();
            dropShadow.setColor(Color.BLACK);
            dropShadow.setRadius(5);
            dropShadow.setOffsetX(3);
            dropShadow.setOffsetY(3);

            // Apply the DropShadow effect to the card
            rec.setEffect(dropShadow);
            rec.setMaxWidth(50);
            rec.setMaxHeight(80);
            if(c.getCost_coins()){
                HBox coinBox = new HBox();
                ImageView coinView = new ImageView(Reward.COIN.getImage());
                coinView.setFitWidth(40);
                coinView.setFitHeight(40);
                coinBox.getChildren().addAll(coinView);
                coinBox.setAlignment(Pos.CENTER);
                rec.getChildren().add(coinBox);
            }
            else if(c.getCost()!= null){
                for (Production p : c.getCost()) {
                    for(int i =0;i<p.getQuantity();i++){
                        ImageView oreView = new ImageView(p.getImage());
                        oreView.setFitWidth(20);
                        oreView.setFitHeight(20);
                        rec.getChildren().add(oreView);
                    }
                }
            }
            rec.setStyle(" -fx-background-radius: 0 0 10 10; -fx-background-color: "+c.getColor().getHexa()+"; -fx-border-color: black; -fx-border-width: 1px; -fx-border-radius: 0 0 10 10; -fx-padding: 5 0 5 0");
            rec.setSpacing(5);
            rec.setAlignment(Pos.TOP_CENTER);
            stackPane.getChildren().add( rec);
            StackPane.setAlignment(rec, Pos.TOP_LEFT);
            StackPane.setMargin(rec, new Insets(0, 0, 0, 10));
        }

        //Set Background color
        card.setStyle("-fx-border-color: black; -fx-border-width: 1px;-fx-background-color: "+c.getColor().getHexa()+"; -fx-border-radius: 10px;-fx-background-radius: 10px; -fx-padding: 10 0 0 0");
        card.getChildren().add(stackPane);
        // Create a DropShadow effect
        DropShadow dropShadow = new DropShadow();
        dropShadow.setColor(Color.GRAY);
        dropShadow.setRadius(5);
        dropShadow.setOffsetX(3);
        dropShadow.setOffsetY(3);

        // Apply the DropShadow effect to the card
        card.setEffect(dropShadow);

        //-------- Create a VBox to display on hover
        VBox buttons = new VBox();
        buttons.setStyle("-fx-background-color: rgba(255,255,255,0.39)");
        buttons.setVisible(false);
        //Button 1
        HBox box1 = new HBox();
        box1.setAlignment(Pos.CENTER);
        box1.setSpacing(15);
        Button button1 = new Button();
        button1.setStyle("-fx-background-color: transparent;");
        ImageView arrowView1 = new ImageView(new Image("arrowButton.png"));
        arrowView1.setFitWidth(100);
        arrowView1.setFitHeight(50);
        button1.setGraphic(arrowView1);
        // Set the action when the button is clicked
        button1.setOnAction(event -> {
            if(player.buildCard(c,false)){
                SevenWondersGUI.changeTurn();
            }else{
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Action impossible");
                alert.setHeaderText(null);
                alert.setContentText("Vous n'avez pas les ressources nécessaires !");
                alert.showAndWait();
            }

        });
        ImageView buildView = new ImageView(new Image("card.png"));
        buildView.setFitWidth(50);
        buildView.setFitHeight(50);
        box1.getChildren().addAll(button1, buildView);
        //Button 2
        HBox box2 = new HBox();
        box2.setAlignment(Pos.CENTER);
        Button button2 = new Button();
        button2.setStyle("-fx-background-color: transparent;");
        ImageView arrowView2 = new ImageView(new Image("arrowButton.png"));
        arrowView2.setFitWidth(100);
        arrowView2.setFitHeight(50);
        button2.setGraphic(arrowView2);
        // Set the action when the button is clicked
        button2.setOnAction(event -> {
            if(player.buildStage(c, false)){
                SevenWondersGUI.changeTurn();
            }else{
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Action impossible");
                alert.setHeaderText(null);
                alert.setContentText("Vous n'avez pas les ressources nécessaires !");
                alert.showAndWait();
            }

        });
        ImageView stageView = new ImageView(new Image("pyramid.png"));
        stageView.setFitWidth(70);
        stageView.setFitHeight(70);
        box2.getChildren().addAll(button2, stageView);
        //Button 3
        HBox box3 = new HBox();
        box3.setAlignment(Pos.CENTER);
        box3.setSpacing(15);
        Button button3 = new Button();
        button3.setStyle("-fx-background-color: transparent;");
        ImageView arrowView3 = new ImageView(new Image("arrowButton.png"));
        arrowView3.setFitWidth(100);
        arrowView3.setFitHeight(50);
        button3.setGraphic(arrowView3);
        // Set the action when the button is clicked
        button3.setOnAction(event -> {
            if(player.sellCard(c)){
                SevenWondersGUI.changeTurn();
            }


        });
        ImageView sellView = new ImageView(new Image("coin.png"));
        sellView.setFitWidth(50);
        sellView.setFitHeight(50);
        box3.getChildren().addAll(button3, sellView);

        buttons.getChildren().addAll(box1,box2, box3);
        buttons.setAlignment(Pos.CENTER);
        buttons.setSpacing(40);


        // Create a StackPane and add the VBox and label
        StackPane finalStack = new StackPane(card);

        // Add event handlers for hover effect
        finalStack.setOnMouseEntered(event -> {
            popup.show(card, event.getScreenX(), event.getScreenY());
            finalStack.getChildren().add(buttons);
            buttons.setVisible(true);
        });

        finalStack.setOnMouseExited(event -> {
            popup.hide();
            finalStack.getChildren().remove(buttons);
            buttons.setVisible(false);
        });

        return finalStack;
    }

     /**
     * Creates a card popup for a given card.
     *
     * @param c the card
     * @return the card popup
     */
    private Popup createCardPopup( Card c){
        logger.debug("Creating card popup for card: {}", c);

        //--------- Create Image ------------
        ImageView imageView2 = new ImageView(c.getCard().getImage());
        double fitWidth = 200;
        double fitHeight = 300;
        imageView2.setFitWidth(fitWidth);
        imageView2.setFitHeight(fitHeight);
        // Create a Rectangle with rounded corners
        Rectangle clipRect = new Rectangle(fitWidth, fitHeight);
        clipRect.setArcHeight(10);
        clipRect.setArcWidth(10);
        // Set the Rectangle as the clip for the ImageView
        imageView2.setClip(clipRect);

        //--------- Create a custom Popup---------------
        Popup popup = new Popup();
        popup.setAutoHide(true);

        //Download Font
        Font.loadFont(getClass().getResourceAsStream("Arneson-g3w6.ttf"), 45);
        // Create a Font object with the downloaded font family and size
        Font font = Font.font("Arneson", 11);

        Font.loadFont(getClass().getResourceAsStream("ArnesonBold-oEvz.ttf"), 45);
        // Create a Font object with the downloaded font family and size
        Font fontBold = Font.font("Arneson Bold", 16);

        // Create a complex layout within the Popup
        VBox popupContent = new VBox();
        popupContent.setAlignment(Pos.BASELINE_LEFT);
        popupContent.setPadding(new Insets(10));
        popupContent.setStyle("-fx-background-color: white;");
        VBox leftContent = new VBox();

        //game.card.Card Title
        Label cardName = new Label(c.getCard().getDisplayName());
        cardName.setFont(fontBold);

        //Set Background color
        Label cardType = new Label(c.getColor().getCardType());
        cardType.setTextFill(Color.valueOf(c.getColor().getHexa()));
        cardType.setFont(font);

        leftContent.getChildren().addAll(cardName, cardType);

        // game.resource.Production

        Label rewardIntro = new Label("Récompense(s):");
        rewardIntro.setFont(font);
        HBox rewardContent = new HBox();
        rewardContent.setAlignment(Pos.CENTER_LEFT);
        rewardContent.setStyle(" -fx-padding: 0 0 0 0;");
        Separator separator1 = new Separator();
        separator1.setStyle("-fx-padding: 10 0 10 0;");
        if(c.getAdvantages() instanceof ComplexReward){
            Label complexIntro = new Label("Pour chaque carte de couleurs : ");
            complexIntro.setFont(font);
            rewardContent.getChildren().add(complexIntro);
            ConditionReward cond =(ConditionReward) c.getAdvantages().getReward();
            for(CardColor color:cond.getCardsImpacted()){
                Label col = new Label(color.getDisplayName() +", ");
                col.setFont(font);
                col.setTextFill(Color.valueOf(color.getHexa()));
                rewardContent.getChildren().add(col);
            }
            Label rewardEnd = new Label();
            String rewards = "Chez " + cond.getSideImpacted().getDisplayName() +
                    ", vous gagnerez : " + c.getAdvantages().getQuantity() + " " + c.getAdvantages().getDisplayName() + "\n";
            rewardEnd.setText(rewards);
            rewardEnd.setFont(font);
            leftContent.getChildren().addAll(separator1,rewardIntro, rewardContent, rewardEnd);
            //rewardContent.getChildren().add(rewardEnd);
        }else{
            if(c.getAdvantages().getReward() == Reward.COIN || c.getAdvantages().getReward() == Reward.VICTORY_POINT){
                ImageView viewReward = new ImageView(c.getAdvantages().getImage());
                viewReward.setFitWidth(40);
                viewReward.setFitHeight(40);
                Label quantity = new Label("x"+c.getAdvantagesQuantity());
                quantity.setFont(font);
                rewardContent.getChildren().addAll(quantity,viewReward);
                leftContent.getChildren().addAll(separator1, rewardContent);
            }
            else{
                for(int i=0;i< c.getAdvantagesQuantity(); i++){
                    ImageView viewReward = new ImageView(c.getAdvantages().getImage());
                    viewReward.setFitWidth(40);
                    viewReward.setFitHeight(40);
                    rewardContent.getChildren().addAll(viewReward);
                }
                leftContent.getChildren().addAll(separator1, rewardContent);
            }
        }


        //Costs
        Label costIntro = new Label("Coût(s):");
        costIntro.setFont(font);
        HBox Costcontent = new HBox();
        Costcontent.setSpacing(5);
        Costcontent.setStyle(" -fx-padding: 0 0 10 0;");
        Costcontent.setAlignment(Pos.CENTER_LEFT);
        Separator separator2 = new Separator();
        separator2.setStyle("-fx-padding: 10 0 10 0;");
        if(c.getCost()!=null) {
            for (Production p : c.getCost()) {
                for(int i=0;i< p.getQuantity(); i++){
                    ImageView resourceView = new ImageView(p.getImage());
                    resourceView.setFitWidth(30);
                    resourceView.setFitHeight(30);
                    Costcontent.getChildren().addAll(resourceView);
                }
            }
        } else if (c.getCost_coins()) {
            System.out.println("cc");
            ImageView resourceView = new ImageView(Reward.COIN.getImage());
            resourceView.setFitWidth(30);
            resourceView.setFitHeight(30);
            Costcontent.getChildren().addAll(resourceView);

        } else{
            Label costLabel = new Label("GRATUITE");
            costLabel.setFont(font);
            Costcontent.getChildren().add(costLabel);
        }
        leftContent.getChildren().addAll(separator2,costIntro, Costcontent);

        //Free With
        if(c.getFree_with()!= null){
            HBox freeWithContents = new HBox();
            freeWithContents.setAlignment(Pos.CENTER_LEFT);
            freeWithContents.setStyle(" -fx-padding: 0 0 10 0;");
            Label intro = new Label("Ou construction gratuite avec:  ");
            intro.setFont(font);
            freeWithContents.getChildren().add(intro);
            Label name = new Label(c.getFree_with().getDisplayName() + ", ");
            name.setFont(font);
            name.setTextFill(Color.valueOf(c.getFree_with().getColor().getHexa()));
            freeWithContents.getChildren().add(name);
            leftContent.getChildren().add(freeWithContents);
        }

        //Free construction
        HBox freeContents = new HBox();
        Separator separator3 = new Separator();
        separator3.setStyle("-fx-padding: 10 0 10 0;");
        if(c.getFuture_free_cards()!= null){
            freeContents.setAlignment(Pos.CENTER_LEFT);
            freeContents.setStyle(" -fx-padding: 0 0 10 0;");
            Label intro = new Label("Future construction gratuite:  ");
            intro.setFont(font);
            freeContents.getChildren().add(intro);
            for (CardEnum e : c.getFuture_free_cards()) {
                Label nameCard = new Label(e.getDisplayName() + ", ");
                nameCard.setFont(font);
                nameCard.setTextFill(Color.valueOf(e.getColor().getHexa()));
                freeContents.getChildren().add(nameCard);
            }
            leftContent.getChildren().addAll(separator3, freeContents);
        }

        leftContent.setSpacing(5);
        leftContent.setStyle("-fx-padding: 20px;");
        leftContent.setAlignment(Pos.BASELINE_LEFT);
        HBox content = new HBox(leftContent, imageView2);
        popupContent.getChildren().addAll(content);
        popup.getContent().add(popupContent);
        return popup;
    }

    public static void main(String[] args) {
        launch(args);
    }
}