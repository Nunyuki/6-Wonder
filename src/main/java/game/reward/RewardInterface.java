package game.reward;

import javafx.scene.image.Image;

/**
 * Interface for a reward that is gained from building buildings or cards.
 */

public interface RewardInterface<T> {

	/**
	 * Returns the type of reward gained.
	 *
	 * @return the type of reward gained
	 */
	T getReward();

	/**
	 * Returns the quantity of reward gained.
	 *
	 * @return the quantity of reward gained
	 */
	int getQuantity();

	Image getImage();

	String getDisplayName();

}
