package game.wonder;

import game.resource.Production;
import game.reward.Reward;
import game.reward.RewardInterface;

import java.util.List;

public class WonderStage {
    private final List<Production> cost;
    private final int stageNumber;
    private boolean built;
    private final List<RewardInterface<Reward>> advantages;

    /**
     * Creates a wonder stage with the given parameters :
     * @param cost the cost it takes to build the stage
     * @param advantages the advantages granted once the stage has been built
     * @param i the number of the stage of the wonder (1,2,3)
     */
    public WonderStage(List<Production> cost, List<RewardInterface<Reward>> advantages, int i) {
        this.cost = cost;
        this.advantages = advantages;
        this.built = false;
        this.stageNumber = i;
    }

    /**
     * Getter of the stage's cost
     * @return the list of production it costs
     */
    public List<Production> getCost() {
        return cost;
    }

    /**
    * Getter of the rewards the stage gives
    * @return the list of rewards
    */
    public List<RewardInterface<Reward>> getAdvantages(){ return advantages;}

    /**
     * Getter of the stage's state
     * @return true or false in function of the stage's state
     */
    public boolean isBuilt() {
        return built;
    }

    /**
     * Setter of the stage's state
     * @param state the stage's state
     */
    public void setState(boolean state) {
        this.built = state;
    }

    /**
     * toString of a wonder stage : display the rewards and the cost of the stage
     * @return String
     */
    @Override
    public String toString() {
        StringBuilder rewards= new StringBuilder();
        for(RewardInterface<Reward> reward : this.advantages){
            rewards.append(reward.getDisplayName()).append(" (").append(reward.getQuantity()).append(")");
        }
        if(this.built){
            return "Étape "+ this.stageNumber +"construite !\nRécompenses de l'étape "+ this.stageNumber+" : "+rewards;
        }else{
            StringBuilder costStage= new StringBuilder();
            for(Production p : this.cost){
                costStage.append(p.toString());
            }
            return "Ressources nécessaires à la construction de l'étape "+ this.stageNumber+" : "+costStage+"\nRécompenses de l'étape "+ this.stageNumber+" : "+rewards;
        }
    }
}