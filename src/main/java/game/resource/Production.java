package game.resource;

import game.reward.RewardInterface;
import javafx.scene.image.Image;

public class Production implements RewardInterface<ResourceEnum> {
    private final ResourceEnum resource;
    private int quantity;

	/**
	 * Creates a new production with the given parameters.
	 * @param resource the enum value representing the type of this production
	 * @param quantity the quantity of this resource
	 */

    public Production(ResourceEnum resource, int quantity){
        this.resource = resource;
        this.quantity = quantity;
    }

    /**
     * Return the enum value representing the resource's type of the production.
     * 
     * @return the enum value representing the resource's type of the production.
     */

    public ResourceEnum getResource() {
        return resource;
    }

    @Override
    public ResourceEnum getReward() {
        return resource;
    }

    /**
     * Returns the quantity of the resource.
     *
     * @return the quantity of the resource.
     */
    public int getQuantity() {
        return quantity;
    }

    @Override
    public Image getImage() {
        return resource.getImage();
    }

    @Override
    public String getDisplayName() {
        return resource.getDisplayName();
    }

    /**
     * Increase the resource's quantity by a number i.
     *
     * @param i a quantity
     */

    public void increaseQuantity(int i){
        this.quantity += i;
    }

    /**
     * Returns a string representation of the production.
     *
     * @return a string representation of the production
     */

    public String toString(){
        return this.resource.getDisplayName() + " (" + this.quantity+")";
    }
}
