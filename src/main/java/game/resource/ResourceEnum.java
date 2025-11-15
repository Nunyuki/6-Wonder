package game.resource;

import game.wonder.WonderEnum;
import javafx.scene.image.Image;

import java.util.Objects;

/**
 * Enumeration representing the different types of resources in the game.
 */

public enum ResourceEnum {

    CLAY("Argile",new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../clay.png")))), WOOD("Bois", new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../wood.png")))), ORE("Minerai", new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../ore.png")))), STONE("Pierre", new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../stone.png")))), GLASS("Verre", new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../glass.png")))), LOOM("Tissu", new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../loom.png")))), PAPYRUS("Papyrus", new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../papyrus.png"))));

    private final String displayName;
    private final Image image;

    /**
     * Creates a new resource enumeration with the given display name.
     * @param name the display name of the resource
     */
    ResourceEnum(String name, Image image) {
        this.displayName = name;
        this.image = image;
    }

    /**
     * Returns the display name of the resource.
     * @return the display name of the resource
     */
    public String getDisplayName() {
        return this.displayName;
    }

    public Image getImage() {
        return image;
    }
}
