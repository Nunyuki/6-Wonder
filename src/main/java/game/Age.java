package game;

import game.card.Card;
import game.card.CardEnum;

import java.util.ArrayList;
import java.util.List;


/**
 * Represents an age in the game of 7 Wonders.
 * <p>
 *     Each age has a number, a set of cards that are specific to that age, and a reward for winning a battle at the end of the age.
 * </p>Each age has a number,
 */


public class Age {
    private final int num;
    private final List<Card> cards;
    private final int PVReward; // game.reward.Reward at the end of a battle

    /**
     * Creates a new age, including its set of cards, and PV reward.
     *
     * @param num the number of the age
     * @param cards the set of cards that are specific to this age
     * @param PVReward the reward for winning a battle at the end of the age
     */
    public Age(int num, List<Card> cards, int PVReward) {
        this.num = num;
        this.cards = cards;
		this.PVReward = PVReward;
    }
    
    public int getNum() {
        return num;
    }
    
    public List<Card> getCards() {
        return cards;
    }
    
    public int getPVReward() {
        return PVReward;
    }

    /**
     * Removes the given card from the set of cards for this age.
     *
     * @param card the card to remove
     */
    public void removeCard(Card card) {
		cards.remove(card);
    }

    /**
     * Removes the corresponding card with the given name from the set of cards for this age.
     *
     * @param name the name of the card to remove
     */
    public void removeCardName(CardEnum name) {
        List<Card> toRemove = new ArrayList<>();
        for (Card card : cards) {
            if (card.getCard().equals(name)) {
                toRemove.add(card);
            }
        }
		cards.removeAll(toRemove);
    }
}
