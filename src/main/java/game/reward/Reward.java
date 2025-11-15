package game.reward;

import game.wonder.WonderEnum;
import javafx.scene.image.Image;

import java.util.Objects;

/**
 * Enumeration representing the various types of rewards in the game.
 */

public enum Reward {
    COIN("Pièce(s)",new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../coin.png")))), SHIELD("Bouclier(s)",new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../shield.png")))), VICTORY_POINT("Point(s) de victoire", new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../victory_point.png"))));
    private final String displayName;
    private final Image image;

    /**
     * Constructor to initialize the display name of the reward.
     * @param displayName the display name of the reward
     */
    Reward(String displayName, Image image){
        this.displayName= displayName;
        this.image = image;
    }

    /**
     * Returns the display name of the reward.
     * @return the display name of the reward
     */
    public String getDisplayName(){
        return displayName;
    }

    public Image getImage(){
        return image;
    }
}
