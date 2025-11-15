package game.card;

/**
 * An enumeration representing the different colors of cards in the game.
 *
 * <p>The colors are:</p>
 * <ul>
 *     <li>BROWN</li>
 *     <li>RED</li>
 *     <li>BLUE</li>
 *     <li>GREY</li>
 *     <li>GREEN</li>
 *     <li>PURPLE</li>
 *     <li>YELLOW</li>
 * </ul>
 */

public enum CardColor {
    BROWN("Marron","Matières premières", "#853509"),RED("Rouge", "Bâtiments militaires", "#B02424FF"), BLUE("Bleue", "Bâtiments civils", "#206bbe" ), GREY("Grise", "Produits manufacturés", "#7c7d83"), GREEN("Verte", "Bâtiments scientifiques", "#308f38"), PURPLE("Violette", "Guildes", "#7b5bdc"), YELLOW("Jaune", "Bâtiments commerciaux", "#ecc026");

    private final String displayName;
    private final String cardType;
    private final String hexa;
    CardColor(String dn, String type, String hexa){
        this.displayName = dn;
        this.cardType= type;
        this.hexa=hexa;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getCardType() {
        return cardType;
    }

    public String getHexa() {
        return hexa;
    }
}
