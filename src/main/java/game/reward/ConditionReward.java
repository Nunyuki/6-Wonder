package game.reward;

import game.Side;
import game.card.CardColor;

import java.util.List;

public class ConditionReward {
    private final List<CardColor> cardsImpacted; //couleur des cartes impactées pour gagner la récompense
    private final Side sideImpacted;
    private final Reward reward;

    public ConditionReward(Reward reward, List<CardColor> cardsImpacted, Side sideImpacted){
        this.reward = reward;
        this.sideImpacted = sideImpacted;
        this.cardsImpacted = cardsImpacted;
    }
    public List<CardColor> getCardsImpacted() {
        return cardsImpacted;
    }

    public Reward getRewardCondition() {
        return reward;
    }

    public Side getSideImpacted() {
        return sideImpacted;
    }
}
