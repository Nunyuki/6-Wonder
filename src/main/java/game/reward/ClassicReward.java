package game.reward;

import javafx.scene.image.Image;

/**
 * This class represents a simple reward, which can be resources, gold, shields of victory points.
 */
public class ClassicReward implements RewardInterface<Reward> {
	private final Reward reward;
	private final int quantity;

	/**
	 * Constructor for game.reward.ClassicReward class.
	 * @param reward the type of reward (resource, coin, shield, victory point)
	 * @param q the quantity of reward
	 */
	public ClassicReward(Reward reward, int q) {
		this.reward = reward;
		quantity = q;
	}

	/**
	 * Returns the type of reward.
	 * @return the game.reward.Reward object representing the type of reward
	 */
	@Override
	public Reward getReward() {
		return reward;
	}

	/**
	 * Returns the quantity of the reward.
	 * @return an integer representing the quantity of reward
	 */
	@Override
	public int getQuantity() {
		return quantity;
	}

	@Override
	public Image getImage() {
		return reward.getImage();
	}

	@Override
	public String getDisplayName() {
		return reward.getDisplayName();
	}

	public String toString(){
		return this.reward.getDisplayName();
	}
}
