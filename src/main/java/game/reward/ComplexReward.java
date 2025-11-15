package game.reward;

import javafx.scene.image.Image;

/**
 * Represents a complex reward, typically used for guild cards.
 */

public class ComplexReward implements RewardInterface<ConditionReward> {
	private final ConditionReward condition;
	private final int quantity;

	public ComplexReward(ConditionReward condition, int quantity){
		this.condition = condition;
		this.quantity = quantity;
	}

	/**
	 * Returns the type of reward for this complex reward.
	 *
	 * @return the reward type
	 */
	@Override
	public ConditionReward getReward() {
		return condition;
	}

	/**
	 * Returns the quantity of reward for this complex reward.
	 *
	 * @return the quantity of the reward (by default 1)
	 */
	@Override
	public int getQuantity() {
		return quantity;
	}

	@Override
	public Image getImage() {
		return condition.getRewardCondition().getImage();
	}

	@Override
	public String getDisplayName() {
		return condition.getRewardCondition().getDisplayName();
	}

}
