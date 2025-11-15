package game.card;

import game.wonder.WonderEnum;
import javafx.scene.image.Image;

import java.util.Objects;

/**
 * The enumeration for all the cards in 7 Wonders game.
 * The enumeration lists all the cards in the game, sorted by color (brown, grey, red, blue, green, purple, yellow).
 * Each card has a unique name that represents it.
 */

public enum CardEnum {
    //Brown Cards
    LUMBER_YARD("Chantier", CardColor.BROWN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../lumber_yard.png")))), STONE_PIT("Cavité", CardColor.BROWN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../stone_pit.png")))),
    CLAY_POOL("Bassin Argileux", CardColor.BROWN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../clay_pool.png")))), ORE_VEIN("Filon", CardColor.BROWN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../ore_vein.png")))),
    SAWMILL("Scierie",CardColor.BROWN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../lumber_yard.png")))), QUARRY("Carrière",CardColor.BROWN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../excavation.png")))),
    BRICKYARD("Briqueterie",CardColor.BROWN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../clay_pool.png")))), FOUNDRY("Fonderie",CardColor.BROWN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../ore_vein.png")))),

    TREE_FARM("Friche", CardColor.BROWN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../lumber_yard.png")))), EXCAVATION("Excavation", CardColor.BROWN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../excavation.png")))),
    CLAY_PIT("Fosse Argileuse", CardColor.BROWN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../clay_pool.png")))), TIMBER_YARD("Exploitation Forestière", CardColor.BROWN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../lumber_yard.png")))),
    FOREST_CAVE("Gisement", CardColor.BROWN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../lumber_yard.png")))),MINE("Mine", CardColor.BROWN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../excavation.png")))),

    //Grey Cards
    LOOM("Métier à tisser", CardColor.GREY, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../loom_card.png")))),GLASSWORKS("Verrerie", CardColor.GREY, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../glasswork.png")))),PRESS("Presse", CardColor.GREY, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../press.png")))),

    //Red cards
    STOCKADE("Palissade",CardColor.RED, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../stockade.png")))),BARRACKS("Caserne",CardColor.RED, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../casern.png")))),
    GUARD_TOWER("Tour de garde",CardColor.RED, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../stockade.png")))),WALLS("Muraille",CardColor.RED, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../stockade.png")))),
    TRAINING_GROUND("Place d'armes",CardColor.RED, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../stockade.png")))), STABLES("Ecuries",CardColor.RED, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../stockade.png")))),
    ARCHERY_RANGE("Champs de tir",CardColor.RED, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../stockade.png")))),FORTIFICATIONS("Fortifications",CardColor.RED, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../casern.png")))),
    CIRCUS("Cirque",CardColor.RED, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../stockade.png")))),ARSENAL("Arsenal",CardColor.RED, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../casern.png")))),SIEGE_WORKSHOP("Atelier de siège",CardColor.RED, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../casern.png")))),

    //Blue Cards
    PAWNSHOP("Prêteur sur gages", CardColor.BLUE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../pantheon.png")))), BATHS("Bains", CardColor.BLUE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../pantheon.png")))),
    ALTAR("Autel", CardColor.BLUE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../pantheon.png")))), THEATER("Théâtre", CardColor.BLUE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../pantheon.png")))),
    AQUEDUCT("Aqueduc", CardColor.BLUE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../pantheon.png")))),TEMPLE("Temple", CardColor.BLUE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../pantheon.png")))),
    STATUE("Statue", CardColor.BLUE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../pantheon.png")))),COURTHOUSE("Tribunal", CardColor.BLUE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../pantheon.png")))),
    SENATE("Sénat", CardColor.BLUE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../pantheon.png")))),PANTHEON("Panthéon", CardColor.BLUE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../pantheon.png")))),
    GARDENS("Jardins", CardColor.BLUE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../pantheon.png")))),TOWN_HALL("Hôtel de ville", CardColor.BLUE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../pantheon.png")))),PALACE("Palace", CardColor.BLUE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../pantheon.png")))),

    //Green Cards
    APOTHECARY("Officine",CardColor.GREEN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../officine.png")))),WORKSHOP("Atelier",CardColor.GREEN,  new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../workshop.png")))),
    SCRIPTORIUM("Scriptorium",CardColor.GREEN,  new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../officine.png")))), DISPENSARY("Dispensaire",CardColor.GREEN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../workshop.png")))),
    LABORATORY("Laboratoire",CardColor.GREEN,  new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../officine.png")))), LIBRARY("Bibliothèque",CardColor.GREEN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../workshop.png")))),
    SCHOOL("Ecole",CardColor.GREEN,  new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../officine.png")))), LODGE("Loge",CardColor.GREEN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../workshop.png")))),
    OBSERVATORY("Oservatoire",CardColor.GREEN,  new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../officine.png")))), UNIVERSITY("Université",CardColor.GREEN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../workshop.png")))),
    ACADEMY("Académie",CardColor.GREEN,  new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../officine.png")))), STUDY("Etude",CardColor.GREEN, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../workshop.png")))),

    //Yellow game.card.Card

    TAVERN("Taverne", CardColor.YELLOW, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../tavern.png")))), EAST_TRADING_POST("Comptoir Est", CardColor.YELLOW, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../east_trading_port.png")))),
    WEST_TRADING_POST("Comptoir Ouest", CardColor.YELLOW,  new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../east_trading_port.png")))), MARKETPLACE("Marché", CardColor.YELLOW, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../east_trading_port.png")))),
    FORUM("Forum", CardColor.YELLOW, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../tavern.png")))), CARAVANSERY("Caravansérail", CardColor.YELLOW, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../east_trading_port.png")))),
    VINEYARD("Vignoble", CardColor.YELLOW, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../tavern.png")))), BAZAR("Bazar", CardColor.YELLOW, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../east_trading_port.png")))),
    HAVEN("Port", CardColor.YELLOW, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../east_trading_port.png")))), LIGHTHOUSE("Phare", CardColor.YELLOW, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../east_trading_port.png")))),
    CHAMBER_OF_COMMERCE("Chambre de commerce", CardColor.YELLOW, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../tavern.png")))), ARENA("Arène", CardColor.YELLOW, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../tavern.png")))),

    //Purple Cards
    WORKERS_GUILD("Guilde des travailleurs",CardColor.PURPLE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../architect_guild.png")))), CRAFTSMENS_GUILD("Guilde des artisans",CardColor.PURPLE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../architect_guild.png")))),
    TRADERS_GUILD("Guilde des commerçants",CardColor.PURPLE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../architect_guild.png")))), PHILOSOPHERS_GUILD("Guilde des philosophes",CardColor.PURPLE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../architect_guild.png")))),
    SPIES_GUILD("Guilde des espions",CardColor.PURPLE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../architect_guild.png")))), STRATEGISTS_GUILD("Guilde des stratèges",CardColor.PURPLE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../architect_guild.png")))),
    SHIPOWNERS_GUILD("Guilde des armateurs",CardColor.PURPLE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../architect_guild.png")))), SCIENTISTS_GUILD("Guilde des scientifiques",CardColor.PURPLE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../architect_guild.png")))),
    MAGISTRATES_GUILD("Guilde des magistrats",CardColor.PURPLE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../architect_guild.png")))), BUILDERS_GUILD("Guilde des bâtisseurs",CardColor.PURPLE, new Image(Objects.requireNonNull(WonderEnum.class.getResourceAsStream("../../architect_guild.png"))));

    private final CardColor color;

    private final String displayName;
    private final Image image;

    CardEnum(String name,CardColor col, Image img){
        color = col;
        displayName = name;
        image = img;
    }

    public String getDisplayName() {
        return displayName;
    }

    public CardColor getColor() {
        return color;
    }

    public Image getImage() {
        return image;
    }
}
