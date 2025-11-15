package game.reward;

import game.wonder.WonderEnum;
import javafx.scene.image.Image;

import java.util.Objects;

/**
 * Enumeration of scientific rewards available in the game.
 * <p>Rewards include: Tablet, Cog, Compass.</p>
 */

public enum ScientificReward implements RewardInterface<Object>{
    TABLET("Tablette", 1, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../tablet.png")))),COG("Rouage",1, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../cog.png")))),COMPASS("Compas",1, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../compass.png"))));
    private final String displayName;
    private final int quantity;

    private final Image image;

    ScientificReward(String name, int quantity, Image image){
        this.displayName=name;
        this.quantity = quantity;
        this.image = image;
    }

    @Override
    public Object getReward() {
        return null;
    }

    @Override
    public int getQuantity() {
        return quantity;
    }

    @Override
    public Image getImage() {
        return image;
    }

    public String getDisplayName() {
        return displayName;
    }
}
