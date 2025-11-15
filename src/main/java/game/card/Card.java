package game.card;

import game.resource.Production;
import game.reward.ComplexReward;
import game.reward.ConditionReward;
import game.reward.RewardInterface;

import java.util.List;

/**
 * Represents a generic card with a name, display name, color, cost, and advantages.
 */
public class Card {
	
	private final CardEnum card;
	private final Boolean cost_coins;
    private final List<Production> cost;
    private final RewardInterface<?> advantages;
	private final List<CardEnum> future_free_cards;
	private final CardEnum free_with;

	/**
	 * Creates a new card with the given parameters.
	 * @param name the enum value representing the type of this card
	 * @param ad the advantage this card provides
	 * @param cost the cost to purchase this card
	 * @param coins a boolean that says if this card costs money or not
	 */
    public Card(CardEnum name, RewardInterface<?> ad, List<Production> cost, Boolean coins, List<CardEnum> free_cards, CardEnum free_with) {
		this.card = name;
		this.cost = cost;
		this.cost_coins = coins;
		this.advantages = ad;
		future_free_cards = free_cards;
		this.free_with = free_with;
	}

	/**
	 * Returns the enum value representing the type of this card.
	 * @return the enum value representing the type of this card
	 */
    public CardEnum getCard() {
    	return card;
    }

	public CardEnum getFree_with() {return free_with;}

	public List<CardEnum> getFuture_free_cards(){
		return future_free_cards;
	}

	/**
	 * Returns the cost to purchase this card.
	 * @return the cost to purchase this card
	 */
    public List<Production> getCost() {
    	return cost;
    }

	public Boolean getCost_coins() {
		return cost_coins;
	}

	/**
	 * Returns the advantages this card provides.
	 * @return the advantages this card provides
	 */
    public RewardInterface<?> getAdvantages() {
    	return advantages;
    }

	public int getAdvantagesQuantity(){
		return this.advantages.getQuantity();
	}

	/**
	 * Returns the color of this card.
	 * @return the color of this card
	 */
	public CardColor getColor() {
		return card.getColor();
	}

	public String toString(){
		StringBuilder costString = new StringBuilder();
		int quantity = this.advantages.getQuantity();
		StringBuilder res = new StringBuilder();
		StringBuilder futureFree = new StringBuilder();
		if(this.getAdvantages() instanceof ComplexReward){
			ConditionReward cond =(ConditionReward) this.getAdvantages().getReward();
			res.append("Pour chaque carte de couleurs : ");
			for(CardColor color:cond.getCardsImpacted()){
				res.append(color.getDisplayName()).append("; ");
			}
			res.append("\nChez ").append(cond.getSideImpacted().getDisplayName());
			res.append(",vous gagnerez :").append(this.getAdvantages().getQuantity()).append(this.getAdvantages().getDisplayName()).append("\n");
		}else{
			res.append(this.advantages.getDisplayName()).append(" (").append(quantity).append(")\n");
		}
		if(future_free_cards != null){
			futureFree.append("Future construction gratuite:");
			for(CardEnum c:future_free_cards) {
				futureFree.append("  ").append(c.getDisplayName());
			}
			futureFree.append("\n");
		}
		String freeWith = "";
		if(free_with != null){
			freeWith = " ou Construction gratuite avec: "+ free_with.getDisplayName();
		}
		if(!this.cost_coins) {
			if (this.cost != null) {
				for (Production production : this.cost) {
					costString.append(production.toString());
				}
				return card.getDisplayName().toUpperCase() + " nécessite " + costString + freeWith + "\nRécompense(s) : " + res + futureFree +"\n";
			}
			return card.getDisplayName().toUpperCase() + " ne nécessite aucune ressource !\n"+"Récompense(s) : "+res+ futureFree +"\n";
		}
		else{
			return card.getDisplayName().toUpperCase() + " nécessite 1 Pièce" + "\nRécompense(s) : " + res + futureFree +"\n";
		}
	}
}
