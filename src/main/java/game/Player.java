package game;

import game.card.Card;
import game.card.CardColor;
import game.card.CardEnum;
import game.card.Hand;
import game.resource.Production;
import game.resource.ResourceEnum;
import game.reward.*;
import game.wonder.Wonder;
import game.wonder.WonderStage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Player implements Comparable<Player>{

    private String name;
    private Hand hand;
    private Wonder wonder;
    private int victoryPoints;
    private int shields;
    private int coins;
    private final List<CardEnum> playedCards;
    private final List<Production> resources;
    private final HashMap<ScientificReward, Integer> scientificRewards;

    private SevenWonders game; //game in which the player is participating

    /**
     * Creates a new player with a given name, an empty hand of cards, and sets their stats to 0.
     */
    public Player(String name) {
        this.name = name;
        this.hand = new Hand();
        this.victoryPoints = 0;
        this.shields = 0;
        this.coins = 0;
        this.playedCards = new ArrayList<>();
        this.resources = new ArrayList<>();
        this.scientificRewards = new HashMap<>();
        this.game = null;
    }

    public void setGame(SevenWonders game) {
        this.game = game;
    }

    /**
     * Returns the list of cards the player has played so far.
     *
     * @return the list of played cards
     */
    public List<CardEnum> getPlayedCards() {
        return playedCards;
    }

    /**
     * Returns whether a given card is in the player's list of played cards.
     *
     * @param c the card to check
     * @return true if the card has been built by the player previously, false otherwise
     */
    public boolean isInPlayedCards(CardEnum c) {
        return getPlayedCards().contains(c);
    }

    /**
     * Returns the number of coins the player has.
     *
     * @return the number of coins
     */
    public int getCoins() {
        return coins;
    }

    /**
     * Returns the name of the player.
     *
     * @return the player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the player.
     *
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the player's hand.
     *
     * @return the player's hand
     */
    public Hand getHand(){
        return hand;
    }

    /**
     * Sets the player's hand to the given hand.
     *
     * @param h the new hand
     */
    public void setHand(Hand h){
        this.hand = h;
    }

    /**
     * Returns the player's victory points.
     *
     * @return the player's victory points
     */
    public int getVictoryPoints() {
        return victoryPoints;
    }

    /**
     * Returns the player's shields.
     *
     * @return the player's shields
     */
    public int getShields() {
        return shields;
    }

    /**
     * Adds a card to the player's list of played cards.
     *
     * @param card the card to add
     */
    public void addPlayedCard(CardEnum... card) {
        this.playedCards.addAll(Arrays.asList(card));
    }

    /**
     * Adds a given number of victory points to the player's total number of victory points.
     *
     * @param value the number of points to add
     */
    public void addVictoryPoints(int value) {
        this.victoryPoints += value;
    }

    /**
     * Adds a given number of coins to the player's total number of coins.
     *
     * @param value the number of coins to add
     */
    public void addCoins(int value) {
        this.coins += value;
    }

    /**
     * Adds a given number of shields to the player's total number of shields.
     *
     * @param value the number of shields to add
     */
    public void addShields(int value) {
        this.shields += value;
    }

    /**
     * Sets the player's number of victory points.
     *
     * @param points the number of victory points to set
     */
    public void setVictoryPoints(int points) {
        this.victoryPoints = points;
    }

    /**
     * Returns the player's hashmap of scientific rewards.
     *
     * @return the player's hashmap of scientific rewards
     */
    public HashMap<ScientificReward, Integer> getScientificRewards() {
        return scientificRewards;
    }

    /**
     * Sells the card selected.
     *
     * @param c the card to sell
     * @return true if the card was indeed sold or false if something went wrong
     */
    public boolean sellCard(Card c) {
        addCoins(3);
        if (getHand().isInHand(c)) {
            hand.removeCardFromName(c.getCard());
            return true;
        }
        return false;
    }

    /**
     * Builds the given card.
     * <p>
     * Checks if the player has the needed resources (return false if they don't) and gives the advantages given by the card to the player.
     *
     * @param c the card to build
     * @param verify verify if we build the card after buying a resource
     * @return true if the card was indeed build or false if something went wrong
     */
    public boolean buildCard(Card c, boolean verify) {
        if(!isInPlayedCards(c.getFree_with())) {
            if (c.getCost_coins()) {
                if (1 > coins) {
                    return false;
                }
                addCoins(-1);
            } else if (c.getCost() != null && !(c.getCost_coins())) {
                for (Production p : c.getCost()) {
                   if(!verify){
                     if(!(checkResources(p.getResource(), p.getQuantity()))){
                       return false;
                     }
                   }
                }
            }
        }
        if (c.getColor().equals(CardColor.GREEN)) {
            addScientificRewards((ScientificReward) c.getAdvantages());
        }
        else if (c.getColor().equals(CardColor.GREY) || c.getColor().equals(CardColor.BROWN)) {
            addResources( (ResourceEnum) c.getAdvantages().getReward(), c.getAdvantagesQuantity());
        }
        else if (c.getColor().equals(CardColor.RED)) {
            addShields(c.getAdvantagesQuantity());
        }
        else if (c.getColor().equals(CardColor.BLUE)) {
            addVictoryPoints(c.getAdvantagesQuantity());
        }
        else if (c.getColor().equals(CardColor.YELLOW)) {
            if(c.getAdvantages() instanceof ClassicReward){
                addCoins(c.getAdvantagesQuantity());
            } else if(c.getAdvantages() instanceof ComplexReward) {
                int quantity = calculateReward(c);
                ConditionReward cond =(ConditionReward) c.getAdvantages().getReward();
                switch (cond.getRewardCondition()){
                    case VICTORY_POINT -> addVictoryPoints(quantity);
                    case COIN -> addCoins(quantity);
                    default -> throw new IllegalArgumentException("Cette récompense n'existe pas ou n'est pas prise en compte !");
                }
            }

        }
        else if (c.getColor().equals(CardColor.PURPLE)){
            int quantity = calculateReward(c);
            ConditionReward cond =(ConditionReward) c.getAdvantages().getReward();
            switch (cond.getRewardCondition()){
                case VICTORY_POINT -> addVictoryPoints(quantity);
                case COIN -> addCoins(quantity);
                default -> throw new IllegalArgumentException("Cette récompense n'existe pas ou n'est pas prise en compte !");
            }
        }
        hand.removeCardFromName(c.getCard());
        addPlayedCard(c.getCard());
        return true;
    }

    /**
     * Calculates the quantity of one reward given by a game.reward.ComplexReward
     * <p>
     * Depending on the side of the condition, it will count the number of card of a particular color and then multiply it
     * by the quantyti given by the reward
     * @param c the card to build
     * @return the quantity to give the player
     */
    private int calculateReward(Card c) {
        ConditionReward cond =(ConditionReward) c.getAdvantages().getReward();
        List<CardColor> cardsImpacted = cond.getCardsImpacted();
        int multiplicator;
        switch (cond.getSideImpacted()){
            case ME -> multiplicator = countCardsOnMe(cardsImpacted);
            case LEFT -> multiplicator = countCardsSide(cardsImpacted, Side.LEFT);
            case RIGHT ->  multiplicator = countCardsSide(cardsImpacted, Side.RIGHT);
            case NEIGHBOURS -> {
                    if(this.game.getPlayers().size() > 2) {
                        multiplicator = countCardsSide(cardsImpacted, Side.LEFT) + countCardsSide(cardsImpacted, Side.RIGHT);
                    }else{
                        multiplicator = countCardsSide(cardsImpacted, Side.RIGHT);
                    }
            }
            case ALL -> {
                if(this.game.getPlayers().size() > 2) {
                     multiplicator = countCardsSide(cardsImpacted, Side.LEFT) + countCardsSide(cardsImpacted, Side.RIGHT) + countCardsOnMe(cardsImpacted);
                }else{
                    multiplicator = countCardsSide(cardsImpacted, Side.RIGHT) + countCardsOnMe(cardsImpacted);
                }
            }
            default -> throw new IllegalArgumentException("Ce côté n'existe pas !");
        }
        return multiplicator*c.getAdvantages().getQuantity();
    }

    /**
     * Count the number of specific cards' color in the player neighbours
     * @param cardsImpacted the list of the card's color we need to count
     * @param side to know if it needs to count in the right or left neighbour
     * @return the quantity of cards of a specific color in the playedCards
     */
    private int countCardsSide(List<CardColor> cardsImpacted, Side side) {
        int mul = 0;
        Player p;
        if(side.equals(Side.RIGHT)){
            p = this.game.getRightNeighbor(this);
        }else{
            p = this.game.getLeftNeighbor(this);
        }
        for(CardEnum c : p.getPlayedCards()){
            if(cardsImpacted.contains(c.getColor())){
                mul++;
            }
        }
        return mul;
    }

    /**
     * Count the number of specific cards' color in the player's playedCards
     * @param cardsImpacted the list of the card's color we need to count
     * @return the quantity of cards of a specific color in the player's playedCards
     */
    private int countCardsOnMe(List<CardColor> cardsImpacted) {
        int mul = 0;
        for(CardEnum c : this.playedCards){
            if(cardsImpacted.contains(c.getColor())){
                mul++;
            }
        }
        return mul;
    }

    /**
     * Sets the list of production of the player.
     * <p>
     * The player begins the game with 0 production for each resource.
     */
    public void setProduction() {
        resources.add(new Production(ResourceEnum.CLAY, 0));
        resources.add(new Production(ResourceEnum.WOOD, 0));
        resources.add(new Production(ResourceEnum.STONE, 0));
        resources.add(new Production(ResourceEnum.ORE, 0));
        resources.add(new Production(ResourceEnum.LOOM, 0));
        resources.add(new Production(ResourceEnum.GLASS, 0));
        resources.add(new Production(ResourceEnum.PAPYRUS, 0));
    }

    /**
     * Checks if the player has a certain quantity of a resource.
     *
     * @param resourceName the resource to check
     * @param quantity the quantity the player needs
     * @return true if the player has enough of the resource, false otherwise
     */
    public boolean checkResources(ResourceEnum resourceName, int quantity) {
        for (Production resource : this.resources) {
            if (resource.getResource() == resourceName) {
                return resource.getQuantity() >= quantity;
            }
        }
        return false;
    }

    /**
     * Increases the production of a given resource.
     *
     * @param resourceName the resource to increase
     * @param quantity the quantity
     */
    public void addResources(ResourceEnum resourceName, int quantity) {
        for (Production resource : this.resources) {
            if (resource.getResource() == resourceName) {
                resource.increaseQuantity(quantity);
                break;
            }
        }
    }

    /**
     * Finds the quantity available for one resource.
     *
     * @param resourceName the resource
     * @return the quantity of the resource
     */
    public int getResourceQuantity(ResourceEnum resourceName) {
        for (Production resource : this.resources) {
            if (resource.getResource() == resourceName) {
                return resource.getQuantity();
            }
        }
        return 0;
    }

    /**
     * Sets the hashmap of scientific rewards.
     * <p>
     * The player begins with 0 quantity of each scientific reward.
     */
    public void setScientificRewards() {
        scientificRewards.put(ScientificReward.COG, 0);
        scientificRewards.put(ScientificReward.COMPASS, 0);
        scientificRewards.put(ScientificReward.TABLET, 0);
    }

    /**
     * Increases the quantity of a scientific reward by 1.
     *
     * @param reward the scientific reward to increase
     */
    public void addScientificRewards(ScientificReward reward) {
        Integer oldValue = getScientificRewards().get(reward);
        scientificRewards.put(reward, oldValue + (Integer) 1);
    }

    /**
     * Sets the wonder of the player.
     * <p>
     * Also gives the starting production given by the wonder.
     *
     * @param wonder the wonder given to the player
     */
    public void setWonder(Wonder wonder) {
        this.wonder = wonder;
        // a changer au fonction de la classe game.wonder.Wonder
        for (Production resource : this.resources) {
            if (resource.getResource() == wonder.getRessource()) {
                resource.increaseQuantity(1);
                break;
            }
        }
    }

    /**
     * Returns a string representation of the player.
     *
     * @return a string representation of the player
     */
    public String toString(){
        String player = "************ TOUR DU JOUEUR : "+this.name+" ************\n";
        StringBuilder resources = new StringBuilder("-------------Ressources du joueur-------------\n");
        for(Production p : this.resources){
            resources.append(p.toString()).append("; ");
        }
        StringBuilder cards = new StringBuilder("-------------Cartes du joueur-------------\n");
        for(CardEnum p : playedCards){
            cards.append(p.getDisplayName()).append("; ");
        }
        StringBuilder scientificPoints= new StringBuilder();
        for(ScientificReward sc : this.scientificRewards.keySet()){
            scientificPoints.append(sc.getDisplayName()).append("(").append(scientificRewards.get(sc)).append("); ");
        }
        String points ="-------------Récapitulatif des différents points-------------\nPoint(s) de victoire : " + this.victoryPoints
                + "\nPièce(s) : "+this.coins +"\nBouclier(s) : " + this.shields
                +"\nEmblèmes sctientifiques : "+ scientificPoints;


        return player+resources+"\n"+cards +"\n"+ points+"\n"+this.wonder.toString();
    }

    /**
     * Builds the stage of the player's wonder.
     * <p>
     * Finds the first stage that hasn't been built yet.
     * Check if the player has the needed resources (return false if he doesn't), if he does, sets the state of the stage to true.
     * <p>If the player has already built all of their stages, the function returns false.</p>
     *
     * @param card the card used to build the game.wonder.Wonder stage
     * @param verify verify if we build the stage after buying a resource
     * @return true or false depending on the success of the function
     */
    public boolean buildStage(Card card, boolean verify){
        for (WonderStage w : wonder.getStages()) {
            if (!w.isBuilt()) {
                List<Production> cost = w.getCost();
                for (Production c : cost) {
                    if(!verify){
                      if(!checkResources(c.getResource(),c.getQuantity())){
                          return false;
                      }
                    }
                }
                w.setState(true);
                for(RewardInterface<?> r: w.getAdvantages()){
                    if(r.getReward() == Reward.VICTORY_POINT){
                        addVictoryPoints(r.getQuantity());
                    }
                    else if(r.getReward() == Reward.SHIELD){
                        addShields(r.getQuantity());
                    }
                    else if(r.getReward() == Reward.COIN){
                        addCoins(r.getQuantity());
                    }
                }
                hand.removeCardFromName(card.getCard());
                return true;
            }
        }
        System.out.println("Toutes les étapes de la merveille ont été construites");
        return false;
    }

  /**
   * Search a needed resource which the player doesn't have for build a wonderstage or a card
   * Only one resource can be bought
   * @param cost The costs' list that the player wants to build
   * @return null or a resource depending on the number of resources needed and the quantity of resources needed
   */
  public Production needResource(List<Production> cost){
    Production need = null;
    for (Production p: cost){
      if(!checkResources(p.getResource(), p.getQuantity())){
        if(p.getQuantity() == getResourceQuantity(p.getResource())+1){
          if(need!=null){
            return null;
          }
          need = p;
        }
        else{
          return null;
        }
      }
    }
    return need;
  }

  public Wonder getWonder(){
    return wonder;
  }

    /**
     * Counts for the player the victory points gained from his scientific cards.
     * <p>
     * For example, if a given player has 1 cog, 1 tablet and 1 compass, he will win 1+1+1+7=10 victory points.
     * @return the number of victory points gained from their scientific cards
     */
    public int countScientificPoints() {
        int resultIdentical = (int) Math.pow(getScientificRewards().get(ScientificReward.COG), 2) + (int) Math.pow(getScientificRewards().get(ScientificReward.COMPASS), 2) + (int) Math.pow(getScientificRewards().get(ScientificReward.TABLET), 2);
        int resultDifferent = Math.min(getScientificRewards().get(ScientificReward.COG), Math.min(getScientificRewards().get(ScientificReward.COMPASS), getScientificRewards().get(ScientificReward.TABLET)));
        return resultIdentical + resultDifferent * 7;
    }

    @Override
    public int compareTo(Player player) {
        return Integer.compare(player.getVictoryPoints()+(player.getCoins()/3)+player.countScientificPoints(), victoryPoints+(coins/3)+countScientificPoints());
    }
}  