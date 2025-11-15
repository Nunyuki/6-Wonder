package game.card;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a hand of cards.
 */

public class Hand {
	private final List<Card> hand;

	/**
	 * Constructs a new game.card.Hand object with an empty list of cards.
	 */
	public Hand() {
		hand = new ArrayList<>();
	}

	/**
	 * Adds a card to the hand if there are less than 7 cards in the hand.
	 *
	 * @param c the card to add to the hand
	 */
	public void add(Card c) {
		if(hand.size() < 7) {
			hand.add(c);
		}
	}

	/**
	 * Returns the current size of the hand.
	 *
	 * @return the size of the hand
	 */
	public int size() {
		return hand.size();
	}

	/**
	 * Removes the card at the specified index from the hand.
	 *
	 * @param i the index of the card to remove
	 */
	public void remove(int i) {
		hand.remove(i);
	}

	/**
	 * Returns the card at the specified index in the hand.
	 *
	 * @param i the index of the card to retrieve
	 * @return the card at the specified index in the hand
	 */
	public Card get(int i) {
		return hand.get(i);
	}

	/**
	 * Returns the list of cards in the hand.
	 *
	 * @return the list of cards in the hand
	 */
	public List<Card> getHand() {
		return hand;
	}

	/**
	 * Returns true if the specified card is in the hand, false otherwise.
	 *
	 * @param c the card to check for in the hand
	 * @return true if the specified card is in the hand, false otherwise
	 */
	public boolean isInHand(Card c) {
		return getHand().contains(c);
	}

	/**
	 * Removes the card in the hand with the specified name.
	 *
	 * @param cardName the name of the card to remove from the hand
	 */
	public void removeCardFromName(CardEnum cardName) {
		for(int i = 0; i < hand.size(); i++) {
			if(hand.get(i).getCard().equals(cardName)) {
				hand.remove(i);
				break;
			}
		}
	}

	/**
	 * Returns a string representation of the hand.
	 *
	 * @return a string representation of the hand
	 */
	public String toString() {
		StringBuilder buffer = new StringBuilder("************ Contenu de la main ************ \n");
		
		for(Card c : this.hand){
			buffer.append((this.hand.indexOf(c) + 1)).append("/ ").append(c.toString());
		}
		
		return buffer+"************ Fin contenu de la main ************";
	}

}