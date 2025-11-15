package game.wonder;

import javafx.scene.image.Image;

import java.util.Objects;

/**
 * An enum representing the wonders in the game.
 */

public enum WonderEnum {
    RHODES("Le Colosse de Rhodes",new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../rhodes.png")))),GIZEH("La grande pyramide de Gizeh",new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../gizeh.png")))),EPHESE("Le Temple d'Artémis à Ephèse",new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../ephese.png")))),
    ALEXANDRIA("Le Phare d'Alexandrie",new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../alexandrie.png")))),BABYLON("Les Jardins suspendus de Babylone", new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../babylone.png")))),
    OLYMPIA("La statue de Zeus à Olympie", new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../olympie.png")))),HALICARNASSUS("La mausolée d'Halicarnasse", new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../halicarnasse.png"))));

    private final Image img;
    private final String displayName;

    WonderEnum(String name, Image img){

        displayName = name;
        this.img = img;
    }

    public Image getImg(){
        return this.img;
    }
    public String getDisplayName() {
        return displayName;
    }
}
