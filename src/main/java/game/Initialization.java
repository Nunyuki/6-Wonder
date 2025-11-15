package game;

import game.card.Card;
import game.card.CardColor;
import game.card.CardEnum;
import game.resource.Production;
import game.resource.ResourceEnum;
import game.reward.*;
import game.wonder.Wonder;
import game.wonder.WonderEnum;
import game.wonder.WonderStage;

import java.util.ArrayList;
import java.util.List;

public class Initialization {

    /**
     * Initializes the list of cards of the Game.Age I
     *
     * @return the list of cards of the Game.Age I
     */
    public static List<Card> createCardAge1(int nbPlayers){
        List<Card> cards = new ArrayList<>();

        if(nbPlayers<=1 || nbPlayers>7){
            throw new IllegalArgumentException("Le nombre de joueurs n'est pas valide");
        }

        //--------BROWN------------
        Card lumberYard = new Card(CardEnum.LUMBER_YARD, new Production(ResourceEnum.WOOD,1), null, false, null, null);
        cards.add(lumberYard);
        //----
        Card stonePit = new Card(CardEnum.STONE_PIT, new Production(ResourceEnum.STONE,1), null,false, null, null);
        cards.add(stonePit);
        //----
        Card clayPool = new Card(CardEnum.CLAY_POOL, new Production(ResourceEnum.CLAY,1), null,false, null, null);
        cards.add(clayPool);
        //----
        Card oreVein = new Card(CardEnum.ORE_VEIN, new Production(ResourceEnum.ORE,1), null,false, null, null);
        cards.add(oreVein);


        //--------GREY------------
        Card loom = new Card(CardEnum.LOOM, new Production(ResourceEnum.LOOM,1), null,false, null, null);
        cards.add(loom);
        //----
        Card glassworks = new Card(CardEnum.GLASSWORKS, new Production(ResourceEnum.GLASS,1), null,false, null, null);
        cards.add(glassworks);
        //----
        Card press = new Card(CardEnum.PRESS, new Production(ResourceEnum.PAPYRUS,1), null,false, null, null);
        cards.add(press);


        //--------RED------------
        List<Production> costStockade = new ArrayList<>();
        costStockade.add(new Production(ResourceEnum.WOOD,1));
        Card stockade = new Card(CardEnum.STOCKADE, new ClassicReward(Reward.SHIELD,1),costStockade,false, null, null);
        cards.add(stockade);
        //----
        List<Production> costBarracks = new ArrayList<>();
        costBarracks.add(new Production(ResourceEnum.ORE,1));
        Card barracks = new Card(CardEnum.BARRACKS, new ClassicReward(Reward.SHIELD,1),costBarracks,false, null, null);
        cards.add(barracks);
        //----
        List<Production> costGuardTower = new ArrayList<>();
        costGuardTower.add(new Production(ResourceEnum.CLAY,1));
        Card guardTower = new Card(CardEnum.GUARD_TOWER, new ClassicReward(Reward.SHIELD,1),costGuardTower,false, null, null);
        cards.add(guardTower);


        //--------GREEN------------
        List<CardEnum> apothecaryFreeCards = new ArrayList<>();
        apothecaryFreeCards.add(CardEnum.STABLES);
        apothecaryFreeCards.add(CardEnum.DISPENSARY);
        List<Production> costApothecary = new ArrayList<>();
        costApothecary.add(new Production(ResourceEnum.LOOM,1));
        Card apothecary = new Card(CardEnum.APOTHECARY, ScientificReward.COMPASS,costApothecary,false, apothecaryFreeCards, null);
        cards.add(apothecary);
        //----
        List<CardEnum> workshopFreeCards = new ArrayList<>();
        workshopFreeCards.add(CardEnum.LABORATORY);
        workshopFreeCards.add(CardEnum.ARCHERY_RANGE);
        List<Production> costWorkshop = new ArrayList<>();
        costWorkshop.add(new Production(ResourceEnum.GLASS,1));
        Card workshop = new Card(CardEnum.WORKSHOP, ScientificReward.COG,costWorkshop,false, workshopFreeCards, null);
        cards.add(workshop);
        //----
        List<CardEnum> scriptoriumFreeCards = new ArrayList<>();
        scriptoriumFreeCards.add(CardEnum.LIBRARY);
        scriptoriumFreeCards.add(CardEnum.COURTHOUSE);
        List<Production> costScriptorium = new ArrayList<>();
        costScriptorium.add(new Production(ResourceEnum.PAPYRUS,1));
        Card scriptorium = new Card(CardEnum.SCRIPTORIUM, ScientificReward.TABLET,costScriptorium,false, scriptoriumFreeCards, null);
        cards.add(scriptorium);


        //--------BLUE------------
        List<CardEnum> altarFreeCards = new ArrayList<>();
        altarFreeCards.add(CardEnum.PANTHEON);
        Card altar = new Card(CardEnum.ALTAR, new ClassicReward(Reward.VICTORY_POINT, 2), null, false, altarFreeCards, null);
        cards.add(altar);


        if(nbPlayers >= 3) {
            //--------BROWN-----------
            Card clayPit = new Card(CardEnum.CLAY_PIT, new Production(ResourceEnum.CLAY, 1), null, true, null, null);
            cards.add(clayPit);
            //----
            Card timberYard = new Card(CardEnum.TIMBER_YARD, new Production(ResourceEnum.WOOD, 1), null, true, null, null);
            cards.add(timberYard);


            //--------BLUE------------
            List<CardEnum> bathsFreeCards = new ArrayList<>();
            bathsFreeCards.add(CardEnum.AQUEDUCT);
            List<Production> costBaths = new ArrayList<>();
            costBaths.add(new Production(ResourceEnum.STONE, 1));
            Card baths = new Card(CardEnum.BATHS, new ClassicReward(Reward.VICTORY_POINT, 3), costBaths, false, bathsFreeCards, null);
            cards.add(baths);
            //----
            List<CardEnum> theaterFreeCards = new ArrayList<>();
            theaterFreeCards.add(CardEnum.GARDENS);
            Card theater = new Card(CardEnum.THEATER, new ClassicReward(Reward.VICTORY_POINT, 2), null, false, theaterFreeCards, null);
            cards.add(theater);


            //------YELLOW------
            List<CardEnum> eastTradingFreeCards = new ArrayList<>();
            eastTradingFreeCards.add(CardEnum.FORUM);
            Card eastTrading = new Card(CardEnum.EAST_TRADING_POST, new ClassicReward(Reward.COIN, 4), null, false, eastTradingFreeCards, null);
            cards.add(eastTrading);
            //----
            Card westTrading = new Card(CardEnum.WEST_TRADING_POST, new ClassicReward(Reward.COIN, 4), null, false, null, null);
            cards.add(westTrading);
            //----
            List<CardEnum> marketplaceFreeCards = new ArrayList<>();
            marketplaceFreeCards.add(CardEnum.CARAVANSERY);
            Card marketplace = new Card(CardEnum.MARKETPLACE, new ClassicReward(Reward.COIN, 3), null, false, marketplaceFreeCards, null);
            cards.add(marketplace);
        }
        if(nbPlayers>= 4){
            //--------BROWN-----------
            Card excavation = new Card(CardEnum.EXCAVATION, new Production(ResourceEnum.STONE, 1), null, true, null, null);
            cards.add(excavation);
            //----
            Card oreVein2 = new Card(CardEnum.ORE_VEIN, new Production(ResourceEnum.ORE,1), null,false, null, null);
            cards.add(oreVein2);
            //----
            Card lumberYard2 = new Card(CardEnum.LUMBER_YARD, new Production(ResourceEnum.WOOD,1), null, false, null, null);
            cards.add(lumberYard2);

            //--------BLUE------------
            List<CardEnum> pawnshopFreeCards = new ArrayList<>();
            pawnshopFreeCards.add(CardEnum.STATUE);
            Card pawnshop = new Card(CardEnum.PAWNSHOP, new ClassicReward(Reward.VICTORY_POINT,3), null,false, pawnshopFreeCards, null);
            cards.add(pawnshop);

            //------RED-------
            List<Production> costGuardTower2 = new ArrayList<>();
            costGuardTower2.add(new Production(ResourceEnum.CLAY,1));
            Card guardTower2 = new Card(CardEnum.GUARD_TOWER, new ClassicReward(Reward.SHIELD,1),costGuardTower2,false, null, null);
            cards.add(guardTower2);

            //--------GREEN--------
            List<CardEnum> scriptoriumFreeCards2 = new ArrayList<>();
            scriptoriumFreeCards2.add(CardEnum.LIBRARY);
            scriptoriumFreeCards2.add(CardEnum.COURTHOUSE);
            List<Production> costScriptorium2 = new ArrayList<>();
            costScriptorium2.add(new Production(ResourceEnum.PAPYRUS,1));
            Card scriptorium2 = new Card(CardEnum.SCRIPTORIUM, ScientificReward.TABLET,costScriptorium2,false, scriptoriumFreeCards2, null);
            cards.add(scriptorium2);

            //------YELLOW------
            Card tavern = new Card(CardEnum.TAVERN, new ClassicReward(Reward.COIN, 5), null, false, null, null);
            cards.add(tavern);
        }
        if(nbPlayers>=5){
            //------BROWN------
            Card stonePit2 = new Card(CardEnum.STONE_PIT, new Production(ResourceEnum.STONE,1), null,false, null, null);
            cards.add(stonePit2);
            //----
            Card clayPool2 = new Card(CardEnum.CLAY_POOL, new Production(ResourceEnum.CLAY,1), null,false, null, null);
            cards.add(clayPool2);
            //---
            Card forestCave = new Card(CardEnum.FOREST_CAVE, new Production(ResourceEnum.WOOD, 1), null, true, null, null);
            cards.add(forestCave);

            //--------BLUE---------
            Card altar2 = new Card(CardEnum.ALTAR, new ClassicReward(Reward.VICTORY_POINT, 2), null, false, altarFreeCards, null);
            cards.add(altar2);

            //------YELLOW------
            Card tavern2 = new Card(CardEnum.TAVERN, new ClassicReward(Reward.COIN, 5), null, false, null, null);
            cards.add(tavern2);

            //-------RED--------
            Card barracks2 = new Card(CardEnum.BARRACKS, new ClassicReward(Reward.SHIELD,1),costBarracks,false, null, null);
            cards.add(barracks2);

            //------GREEN-------
            Card apothecary2 = new Card(CardEnum.APOTHECARY, ScientificReward.COMPASS,costApothecary,false, apothecaryFreeCards, null);
            cards.add(apothecary2);
        }
        if(nbPlayers>=6){
            //------BROWN--------
            Card treeFarm = new Card(CardEnum.TREE_FARM, new Production(ResourceEnum.WOOD, 1), null, true, null, null);
            cards.add(treeFarm);
            //---
            Card mine = new Card(CardEnum.MINE, new Production(ResourceEnum.ORE, 1), null, true, null, null);
            cards.add(mine);


            //--------GREY------------
            Card loom2 = new Card(CardEnum.LOOM, new Production(ResourceEnum.LOOM,1), null,false, null, null);
            cards.add(loom2);
            //----
            Card glassworks2 = new Card(CardEnum.GLASSWORKS, new Production(ResourceEnum.GLASS,1), null,false, null, null);
            cards.add(glassworks2);
            //----
            Card press2 = new Card(CardEnum.PRESS, new Production(ResourceEnum.PAPYRUS,1), null,false, null, null);
            cards.add(press2);

            //--------BLUE-------
            List<CardEnum> theaterFreeCards2 = new ArrayList<>();
            theaterFreeCards2.add(CardEnum.GARDENS);
            Card theater2 = new Card(CardEnum.THEATER, new ClassicReward(Reward.VICTORY_POINT, 2), null, false, theaterFreeCards2, null);
            cards.add(theater2);

            //-------YELLOW--------
            List<CardEnum> marketplaceFreeCards2 = new ArrayList<>();
            marketplaceFreeCards2.add(CardEnum.CARAVANSERY);
            Card marketplace2 = new Card(CardEnum.EAST_TRADING_POST, new ClassicReward(Reward.COIN, 3), null, false, marketplaceFreeCards2, null);
            cards.add(marketplace2);
        }
        if(nbPlayers==7){
            //--------BLUE------------
            List<CardEnum> bathsFreeCards2 = new ArrayList<>();
            bathsFreeCards2.add(CardEnum.AQUEDUCT);
            List<Production> costBaths2 = new ArrayList<>();
            costBaths2.add(new Production(ResourceEnum.STONE, 1));
            Card baths2 = new Card(CardEnum.BATHS, new ClassicReward(Reward.VICTORY_POINT, 3), costBaths2, false, bathsFreeCards2, null);
            cards.add(baths2);

            List<CardEnum> pawnshopFreeCards2 = new ArrayList<>();
            pawnshopFreeCards2.add(CardEnum.STATUE);
            Card pawnshop2 = new Card(CardEnum.PAWNSHOP, new ClassicReward(Reward.VICTORY_POINT,3), null,false, pawnshopFreeCards2, null);
            cards.add(pawnshop2);

            //--------RED------------
            List<Production> costStockade2 = new ArrayList<>();
            costStockade2.add(new Production(ResourceEnum.WOOD,1));
            Card stockade2 = new Card(CardEnum.STOCKADE, new ClassicReward(Reward.SHIELD,1),costStockade2,false, null, null);
            cards.add(stockade2);

            //------YELLOW------
            List<CardEnum> eastTradingFreeCards2 = new ArrayList<>();
            eastTradingFreeCards2.add(CardEnum.FORUM);
            Card eastTrading2 = new Card(CardEnum.EAST_TRADING_POST, new ClassicReward(Reward.COIN, 4), null, false, eastTradingFreeCards2, null);
            cards.add(eastTrading2);
            //----
            Card westTrading2 = new Card(CardEnum.WEST_TRADING_POST, new ClassicReward(Reward.COIN, 4), null, false, null, null);
            cards.add(westTrading2);
            //----
            Card tavern3 = new Card(CardEnum.TAVERN, new ClassicReward(Reward.COIN, 5), null, false, null, null);
            cards.add(tavern3);

            //------GREEN-----
            List<CardEnum> workshopFreeCards2 = new ArrayList<>();
            workshopFreeCards2.add(CardEnum.LABORATORY);
            workshopFreeCards2.add(CardEnum.ARCHERY_RANGE);
            List<Production> costWorkshop2 = new ArrayList<>();
            costWorkshop2.add(new Production(ResourceEnum.GLASS,1));
            Card workshop2 = new Card(CardEnum.WORKSHOP, ScientificReward.COG,costWorkshop2,false, workshopFreeCards2, null);
            cards.add(workshop2);
        }


        return cards;
    }

    /**
     * Initializes the list of cards of the Game.Age II
     *
     * @return the list of cards of the Game.Age II
     */
    public static List<Card> createCardAge2(int nbPlayers){
        List<Card> cards = new ArrayList<>();

        if(nbPlayers<=1 || nbPlayers>7){
            throw new IllegalArgumentException("Le nombre de joueurs n'est pas valide");
        }

        //--------BROWN------------
        List<Production> costSawmill = new ArrayList<>();
        Card sawmill = new Card(CardEnum.SAWMILL, new Production(ResourceEnum.WOOD,2),costSawmill, true, null, null);
        cards.add(sawmill);
        //----
        List<Production> costQuarry = new ArrayList<>();
        Card quarry = new Card(CardEnum.QUARRY, new Production(ResourceEnum.STONE,2),costQuarry, true, null, null);
        cards.add(quarry);
        //----
        List<Production> costBrickyard = new ArrayList<>();
        Card brickyard = new Card(CardEnum.BRICKYARD, new Production(ResourceEnum.CLAY,2),costBrickyard, true, null, null);
        cards.add(brickyard);
        //----
        List<Production> costFoundry = new ArrayList<>();
        Card foundry = new Card(CardEnum.FOUNDRY, new Production(ResourceEnum.ORE,2),costFoundry, true, null, null);
        cards.add(foundry);


        //--------GREY------------
        Card loom = new Card(CardEnum.LOOM, new Production(ResourceEnum.LOOM,1), null, false, null, null);
        cards.add(loom);
        //----
        Card glassworks = new Card(CardEnum.GLASSWORKS, new Production(ResourceEnum.GLASS,1), null, false, null, null);
        cards.add(glassworks);
        //----
        Card press = new Card(CardEnum.PRESS, new Production(ResourceEnum.PAPYRUS,1), null, false, null, null);
        cards.add(press);


        //--------RED------------
        List<CardEnum> wallsFreeCards = new ArrayList<>();
        wallsFreeCards.add(CardEnum.FORTIFICATIONS);
        List<Production> costWalls = new ArrayList<>();
        costWalls.add(new Production(ResourceEnum.STONE,3));
        Card walls = new Card(CardEnum.WALLS, new ClassicReward(Reward.SHIELD,2),costWalls,false, wallsFreeCards, null);
        cards.add(walls);
        //----
        List<Production> costStables = new ArrayList<>();
        costStables.add(new Production(ResourceEnum.WOOD,1));
        costStables.add(new Production(ResourceEnum.ORE,1));
        costStables.add(new Production(ResourceEnum.CLAY,1));
        Card stables = new Card(CardEnum.STABLES, new ClassicReward(Reward.SHIELD,2),costStables,false, null, CardEnum.APOTHECARY);
        cards.add(stables);


        //--------BLUE------------
        List<Production> costCourthouse = new ArrayList<>();
        costCourthouse.add(new Production(ResourceEnum.CLAY,2));
        costCourthouse.add(new Production(ResourceEnum.LOOM,1));
        Card courthouse = new Card(CardEnum.COURTHOUSE, new ClassicReward(Reward.VICTORY_POINT,4), costCourthouse,false, null, CardEnum.SCRIPTORIUM);
        cards.add(courthouse);


        //--------GREEN------------
        List<CardEnum> dispensaryFreeCards = new ArrayList<>();
        dispensaryFreeCards.add(CardEnum.LODGE);
        List<Production> costDispensary = new ArrayList<>();
        costDispensary.add(new Production(ResourceEnum.ORE,2));
        costDispensary.add(new Production(ResourceEnum.GLASS,1));
        Card dispensary = new Card(CardEnum.DISPENSARY, ScientificReward.COMPASS,costDispensary,false, dispensaryFreeCards, CardEnum.APOTHECARY);
        cards.add(dispensary);
        //----
        List<CardEnum> laboFreeCards = new ArrayList<>();
        laboFreeCards.add(CardEnum.SIEGE_WORKSHOP);
        laboFreeCards.add(CardEnum.OBSERVATORY);
        List<Production> costLaboratory = new ArrayList<>();
        costLaboratory.add(new Production(ResourceEnum.CLAY,2));
        costLaboratory.add(new Production(ResourceEnum.PAPYRUS,1));
        Card laboratory = new Card(CardEnum.LABORATORY, ScientificReward.COG,costLaboratory,false, laboFreeCards, CardEnum.WORKSHOP);
        cards.add(laboratory);
        //----
        List<CardEnum> libraryFreeCards = new ArrayList<>();
        libraryFreeCards.add(CardEnum.SENATE);
        libraryFreeCards.add(CardEnum.UNIVERSITY);
        List<Production> costLibrary = new ArrayList<>();
        costLibrary.add(new Production(ResourceEnum.LOOM,1));
        costLibrary.add(new Production(ResourceEnum.STONE,2));
        Card library = new Card(CardEnum.LIBRARY, ScientificReward.TABLET,costLibrary,false, libraryFreeCards,CardEnum.SCRIPTORIUM);
        cards.add(library);
        //----
        List<CardEnum> schoolFreeCards = new ArrayList<>();
        schoolFreeCards.add(CardEnum.STUDY);
        schoolFreeCards.add(CardEnum.ACADEMY);
        List<Production> costSchool = new ArrayList<>();
        costSchool.add(new Production(ResourceEnum.WOOD,1));
        costSchool.add(new Production(ResourceEnum.PAPYRUS,1));
        Card school = new Card(CardEnum.SCHOOL, ScientificReward.TABLET,costSchool,false, schoolFreeCards, null);
        cards.add(school);

        if(nbPlayers>=3){
            //--------RED--------
            List<Production> costArcheryRange = new ArrayList<>();
            costArcheryRange.add(new Production(ResourceEnum.ORE,1));
            costArcheryRange.add(new Production(ResourceEnum.WOOD,2));
            Card archeryRange = new Card(CardEnum.ARCHERY_RANGE, new ClassicReward(Reward.SHIELD,2),costArcheryRange,false, null, CardEnum.WORKSHOP);
            cards.add(archeryRange);

            //--------BLUE------------
            List<Production> costAqueduct = new ArrayList<>();
            costAqueduct.add(new Production(ResourceEnum.STONE,3));
            Card aqueduct = new Card(CardEnum.AQUEDUCT, new ClassicReward(Reward.VICTORY_POINT,5), costAqueduct,false, null, CardEnum.BATHS);
            cards.add(aqueduct);
            //----
            List<Production> costTemple = new ArrayList<>();
            costTemple.add(new Production(ResourceEnum.WOOD,1));
            costTemple.add(new Production(ResourceEnum.CLAY,1));
            costTemple.add(new Production(ResourceEnum.GLASS,1));
            Card temple = new Card(CardEnum.TEMPLE, new ClassicReward(Reward.VICTORY_POINT,3), costTemple,false, null, null);
            cards.add(temple);
            //----
            List<Production> costStatue = new ArrayList<>();
            costStatue.add(new Production(ResourceEnum.WOOD,1));
            costStatue.add(new Production(ResourceEnum.ORE,2));
            Card statue = new Card(CardEnum.STATUE, new ClassicReward(Reward.VICTORY_POINT,4), costStatue,false, null, CardEnum.PAWNSHOP);
            cards.add(statue);

            //------YELLOW------
            List<CardEnum> forumFreeCards = new ArrayList<>();
            forumFreeCards.add(CardEnum.HAVEN);
            Card forum = new Card(CardEnum.FORUM, new ClassicReward(Reward.COIN, 4), null, false, forumFreeCards, CardEnum.EAST_TRADING_POST);
            cards.add(forum);
            //----
            List<CardColor> impactedVineyard = new ArrayList<>();
            impactedVineyard.add(CardColor.BROWN);
            Card vineyard = new Card(CardEnum.VINEYARD, new ComplexReward(new ConditionReward(Reward.COIN,impactedVineyard,Side.ALL),1), null, false, null, null);
            cards.add(vineyard);
            //----
            List<Production> costCaravan = new ArrayList<>();
            costCaravan.add(new Production(ResourceEnum.WOOD,2));
            List<CardEnum> caravanseryFreeCards = new ArrayList<>();
            caravanseryFreeCards.add(CardEnum.LIGHTHOUSE);
            Card caravansery = new Card(CardEnum.CARAVANSERY, new ClassicReward(Reward.COIN, 4), costCaravan, false, caravanseryFreeCards, CardEnum.MARKETPLACE);
            cards.add(caravansery);
        }
        if(nbPlayers>=4){

            //--------BROWN------------
            List<Production> costSawmill2 = new ArrayList<>();
            Card sawmill2 = new Card(CardEnum.SAWMILL, new Production(ResourceEnum.WOOD,2),costSawmill2, true, null, null);
            cards.add(sawmill2);
            //----
            List<Production> costQuarry2 = new ArrayList<>();
            Card quarry2 = new Card(CardEnum.QUARRY, new Production(ResourceEnum.STONE,2),costQuarry2, true, null, null);
            cards.add(quarry2);
            //----
            List<Production> costBrickyard2 = new ArrayList<>();
            Card brickyard2 = new Card(CardEnum.BRICKYARD, new Production(ResourceEnum.CLAY,2),costBrickyard2, true, null, null);
            cards.add(brickyard2);
            //----
            List<Production> costFoundry2 = new ArrayList<>();
            Card foundry2 = new Card(CardEnum.FOUNDRY, new Production(ResourceEnum.ORE,2),costFoundry2, true, null, null);
            cards.add(foundry2);

            //--------RED--------
            List<CardEnum> trainingFreeCards = new ArrayList<>();
            trainingFreeCards.add(CardEnum.CIRCUS);
            List<Production> costTrainingGround = new ArrayList<>();
            costTrainingGround.add(new Production(ResourceEnum.ORE,2));
            costTrainingGround.add(new Production(ResourceEnum.WOOD,1));
            Card trainingGround = new Card(CardEnum.TRAINING_GROUND, new ClassicReward(Reward.SHIELD,2),costTrainingGround,false, trainingFreeCards, null);
            cards.add(trainingGround);

            //------YELLOW------
            List<CardColor> impactedBazar = new ArrayList<>();
            impactedBazar.add(CardColor.GREY);
            Card bazar = new Card(CardEnum.BAZAR, new ComplexReward(new ConditionReward(Reward.COIN,impactedBazar,Side.ALL),2), null, false, null, null);
            cards.add(bazar);


            //--------GREEN------------
            List<CardEnum> dispensaryFreeCards2 = new ArrayList<>();
            dispensaryFreeCards2.add(CardEnum.LODGE);
            List<Production> costDispensary2 = new ArrayList<>();
            costDispensary2.add(new Production(ResourceEnum.ORE,2));
            costDispensary2.add(new Production(ResourceEnum.GLASS,1));
            Card dispensary2 = new Card(CardEnum.DISPENSARY, ScientificReward.COMPASS,costDispensary2,false, dispensaryFreeCards2, CardEnum.APOTHECARY);
            cards.add(dispensary2);
        }

        if(nbPlayers>=5){

            //--------GREY------------
            Card loom2 = new Card(CardEnum.LOOM, new Production(ResourceEnum.LOOM,1), null,false, null, null);
            cards.add(loom2);
            //----
            Card glassworks2 = new Card(CardEnum.GLASSWORKS, new Production(ResourceEnum.GLASS,1), null,false, null, null);
            cards.add(glassworks2);
            //----
            Card press2 = new Card(CardEnum.PRESS, new Production(ResourceEnum.PAPYRUS,1), null,false, null, null);
            cards.add(press2);

            //--------BLUE------------
            List<Production> costCourthouse2 = new ArrayList<>();
            costCourthouse2.add(new Production(ResourceEnum.CLAY,2));
            costCourthouse2.add(new Production(ResourceEnum.LOOM,1));
            Card courthouse2 = new Card(CardEnum.COURTHOUSE, new ClassicReward(Reward.VICTORY_POINT,4), costCourthouse2,false, null, CardEnum.SCRIPTORIUM);
            cards.add(courthouse2);

            //----RED-----
            List<Production> costStables2 = new ArrayList<>();
            costStables2.add(new Production(ResourceEnum.WOOD,1));
            costStables2.add(new Production(ResourceEnum.ORE,1));
            costStables2.add(new Production(ResourceEnum.CLAY,1));
            Card stables2 = new Card(CardEnum.STABLES, new ClassicReward(Reward.SHIELD,2),costStables2,false, null, CardEnum.APOTHECARY);
            cards.add(stables2);

            //----YELLOW
            List<Production> costCaravan2 = new ArrayList<>();
            costCaravan2.add(new Production(ResourceEnum.WOOD,2));
            List<CardEnum> caravanseryFreeCards2 = new ArrayList<>();
            caravanseryFreeCards2.add(CardEnum.LIGHTHOUSE);
            Card caravansery2 = new Card(CardEnum.CARAVANSERY, new ClassicReward(Reward.COIN, 4), costCaravan2, false, caravanseryFreeCards2, CardEnum.MARKETPLACE);
            cards.add(caravansery2);

            //----GREEN-----
            List<CardEnum> laboFreeCards2 = new ArrayList<>();
            laboFreeCards2.add(CardEnum.SIEGE_WORKSHOP);
            laboFreeCards2.add(CardEnum.OBSERVATORY);
            List<Production> costLaboratory2 = new ArrayList<>();
            costLaboratory2.add(new Production(ResourceEnum.CLAY,2));
            costLaboratory2.add(new Production(ResourceEnum.PAPYRUS,1));
            Card laboratory2 = new Card(CardEnum.LABORATORY, ScientificReward.COG,costLaboratory2,false, laboFreeCards2, CardEnum.WORKSHOP);
            cards.add(laboratory2);
        }
        if(nbPlayers>=6){

            //--------RED--------
            List<Production> costArcheryRange2 = new ArrayList<>();
            costArcheryRange2.add(new Production(ResourceEnum.ORE,1));
            costArcheryRange2.add(new Production(ResourceEnum.WOOD,2));
            Card archeryRange2 = new Card(CardEnum.ARCHERY_RANGE, new ClassicReward(Reward.SHIELD,2),costArcheryRange2,false, null, CardEnum.WORKSHOP);
            cards.add(archeryRange2);
            //-----
            List<CardEnum> trainingFreeCards2 = new ArrayList<>();
            trainingFreeCards2.add(CardEnum.CIRCUS);
            List<Production> costTrainingGround2 = new ArrayList<>();
            costTrainingGround2.add(new Production(ResourceEnum.ORE,2));
            costTrainingGround2.add(new Production(ResourceEnum.WOOD,1));
            Card trainingGround2 = new Card(CardEnum.TRAINING_GROUND, new ClassicReward(Reward.SHIELD,2),costTrainingGround2,false, trainingFreeCards2, null);
            cards.add(trainingGround2);

            //--------BLUE--------
            List<Production> costTemple2 = new ArrayList<>();
            costTemple2.add(new Production(ResourceEnum.WOOD,1));
            costTemple2.add(new Production(ResourceEnum.CLAY,1));
            costTemple2.add(new Production(ResourceEnum.GLASS,1));
            Card temple2 = new Card(CardEnum.TEMPLE, new ClassicReward(Reward.VICTORY_POINT,3), costTemple2,false, null, null);
            cards.add(temple2);

            //------YELLOW------
            List<CardEnum> forumFreeCards2 = new ArrayList<>();
            forumFreeCards2.add(CardEnum.HAVEN);
            Card forum2 = new Card(CardEnum.FORUM, new ClassicReward(Reward.COIN, 4), null, false, forumFreeCards2, CardEnum.EAST_TRADING_POST);
            cards.add(forum2);
            //----
            List<CardColor> impactedVineyard2 = new ArrayList<>();
            impactedVineyard2.add(CardColor.BROWN);
            Card vineyard2 = new Card(CardEnum.VINEYARD, new ComplexReward(new ConditionReward(Reward.COIN,impactedVineyard2,Side.ALL),1), null, false, null, null);
            cards.add(vineyard2);
            //----
            List<Production> costCaravan3 = new ArrayList<>();
            costCaravan3.add(new Production(ResourceEnum.WOOD,2));
            List<CardEnum> caravanseryFreeCards3 = new ArrayList<>();
            caravanseryFreeCards3.add(CardEnum.LIGHTHOUSE);
            Card caravansery3 = new Card(CardEnum.CARAVANSERY, new ClassicReward(Reward.COIN, 4), costCaravan3, false, caravanseryFreeCards3, CardEnum.MARKETPLACE);
            cards.add(caravansery3);

            //------GREEN-------
            List<CardEnum> libraryFreeCards2 = new ArrayList<>();
            libraryFreeCards2.add(CardEnum.SENATE);
            libraryFreeCards2.add(CardEnum.UNIVERSITY);
            List<Production> costLibrary2 = new ArrayList<>();
            costLibrary2.add(new Production(ResourceEnum.LOOM,1));
            costLibrary2.add(new Production(ResourceEnum.STONE,2));
            Card library2 = new Card(CardEnum.LIBRARY, ScientificReward.TABLET,costLibrary2,false, libraryFreeCards2,CardEnum.SCRIPTORIUM);
            cards.add(library2);
        }
        if(nbPlayers==7){
            //--------BLUE------------
            List<Production> costAqueduct2 = new ArrayList<>();
            costAqueduct2.add(new Production(ResourceEnum.STONE,3));
            Card aqueduct2 = new Card(CardEnum.AQUEDUCT, new ClassicReward(Reward.VICTORY_POINT,5), costAqueduct2,false, null, CardEnum.BATHS);
            cards.add(aqueduct2);
            //----
            List<Production> costStatue2 = new ArrayList<>();
            costStatue2.add(new Production(ResourceEnum.WOOD,1));
            costStatue2.add(new Production(ResourceEnum.ORE,2));
            Card statue2 = new Card(CardEnum.STATUE, new ClassicReward(Reward.VICTORY_POINT,4), costStatue2,false, null, CardEnum.PAWNSHOP);
            cards.add(statue2);

            //----GREEN----
            List<CardEnum> schoolFreeCards2 = new ArrayList<>();
            schoolFreeCards2.add(CardEnum.STUDY);
            schoolFreeCards2.add(CardEnum.ACADEMY);
            List<Production> costSchool2 = new ArrayList<>();
            costSchool2.add(new Production(ResourceEnum.WOOD,1));
            costSchool2.add(new Production(ResourceEnum.PAPYRUS,1));
            Card school2 = new Card(CardEnum.SCHOOL, ScientificReward.TABLET,costSchool2,false, schoolFreeCards2, null);
            cards.add(school2);

            //------YELLOW------
            List<CardEnum> forumFreeCards3 = new ArrayList<>();
            forumFreeCards3.add(CardEnum.HAVEN);
            Card forum3 = new Card(CardEnum.FORUM, new ClassicReward(Reward.COIN, 4), null, false, forumFreeCards3, CardEnum.EAST_TRADING_POST);
            cards.add(forum3);
            //----
            List<CardColor> impactedBazar2 = new ArrayList<>();
            impactedBazar2.add(CardColor.GREY);
            Card bazar2 = new Card(CardEnum.BAZAR, new ComplexReward(new ConditionReward(Reward.COIN,impactedBazar2,Side.ALL),2), null, false, null, null);
            cards.add(bazar2);

            //--------RED------------
            List<CardEnum> wallsFreeCards2 = new ArrayList<>();
            wallsFreeCards2.add(CardEnum.FORTIFICATIONS);
            List<Production> costWalls2 = new ArrayList<>();
            costWalls2.add(new Production(ResourceEnum.STONE,3));
            Card walls2 = new Card(CardEnum.WALLS, new ClassicReward(Reward.SHIELD,2),costWalls2,false, wallsFreeCards2, null);
            cards.add(walls2);
            //-----
            List<CardEnum> trainingFreeCards3 = new ArrayList<>();
            trainingFreeCards3.add(CardEnum.CIRCUS);
            List<Production> costTrainingGround3 = new ArrayList<>();
            costTrainingGround3.add(new Production(ResourceEnum.ORE,2));
            costTrainingGround3.add(new Production(ResourceEnum.WOOD,1));
            Card trainingGround3 = new Card(CardEnum.TRAINING_GROUND, new ClassicReward(Reward.SHIELD,2),costTrainingGround3,false, trainingFreeCards3, null);
            cards.add(trainingGround3);
        }


        return cards;
    }

    /**
     * Initializes the list of cards of the Game.Age III
     *
     * @return the list of cards of the Game.Age III
     */
    public static List<Card> createCardAge3(int nbPlayers){
        List<Card> cards = new ArrayList<>();

        if(nbPlayers<=1 || nbPlayers>7){
            throw new IllegalArgumentException("Le nombre de joueurs n'est pas validé");
        }

        //--------RED------------
        List<Production> costFortifications = new ArrayList<>();
        costFortifications.add(new Production(ResourceEnum.STONE,1));
        costFortifications.add(new Production(ResourceEnum.ORE,3));
        Card fortifications = new Card(CardEnum.FORTIFICATIONS, new ClassicReward(Reward.SHIELD,3),costFortifications,false, null, CardEnum.WALLS);
        cards.add(fortifications);
        //----
        List<Production> costArsenal = new ArrayList<>();
        costArsenal.add(new Production(ResourceEnum.WOOD,2));
        costArsenal.add(new Production(ResourceEnum.ORE,1));
        costArsenal.add(new Production(ResourceEnum.LOOM,1));
        Card arsenal = new Card(CardEnum.ARSENAL, new ClassicReward(Reward.SHIELD,3),costArsenal,false, null, null);
        cards.add(arsenal);

        //--------PURPLE------------
        List<Production> costMagistrate = new ArrayList<>();
        costMagistrate.add(new Production(ResourceEnum.WOOD,3));
        costMagistrate.add(new Production(ResourceEnum.STONE,1));
        costMagistrate.add(new Production(ResourceEnum.LOOM,1));
        List<CardColor> impactedMagistrate = new ArrayList<>();
        impactedMagistrate.add(CardColor.BLUE);
        Card magistrate = new Card(CardEnum.MAGISTRATES_GUILD, new ComplexReward(new ConditionReward(Reward.VICTORY_POINT,impactedMagistrate,Side.NEIGHBOURS),1),costMagistrate,false, null, null);
        cards.add(magistrate);


        //--------BLUE------------
        List<Production> costPantheon = new ArrayList<>();
        costPantheon.add(new Production(ResourceEnum.CLAY,2));
        costPantheon.add(new Production(ResourceEnum.ORE,1));
        costPantheon.add(new Production(ResourceEnum.PAPYRUS,1));
        costPantheon.add(new Production(ResourceEnum.LOOM,1));
        costPantheon.add(new Production(ResourceEnum.GLASS,1));
        Card pantheon = new Card(CardEnum.PANTHEON, new ClassicReward(Reward.VICTORY_POINT,7), costPantheon,false, null, CardEnum.ALTAR);
        cards.add(pantheon);
        //----
        List<Production> costGardens = new ArrayList<>();
        costGardens.add(new Production(ResourceEnum.WOOD,1));
        costGardens.add(new Production(ResourceEnum.CLAY,2));
        Card gardens = new Card(CardEnum.GARDENS, new ClassicReward(Reward.VICTORY_POINT,5), costGardens,false, null, CardEnum.THEATER);
        cards.add(gardens);

        //--------PURPLE------------
        List<Production> costWorkers = new ArrayList<>();
        costWorkers.add(new Production (ResourceEnum.ORE,2));
        costWorkers.add(new Production (ResourceEnum.STONE,1));
        costWorkers.add(new Production (ResourceEnum.WOOD,1));
        costWorkers.add(new Production (ResourceEnum.CLAY,1));
        List<CardColor> impactedWorkers = new ArrayList<>();
        impactedWorkers.add(CardColor.BROWN);
        Card workers =new Card(CardEnum.WORKERS_GUILD,new ComplexReward(new ConditionReward(Reward.VICTORY_POINT,impactedWorkers,Side.NEIGHBOURS),1),costWorkers,false, null,null);
        cards.add(workers);
        //----
        List<Production> costCraftmens = new ArrayList<>();
        costCraftmens.add(new Production (ResourceEnum.ORE,2));
        costCraftmens.add(new Production (ResourceEnum.STONE,2));
        List<CardColor> impacted = new ArrayList<>();
        impacted.add(CardColor.GREY);
        Card craftmens =new Card(CardEnum.CRAFTSMENS_GUILD,new ComplexReward(new ConditionReward(Reward.VICTORY_POINT,impacted,Side.NEIGHBOURS),2),costCraftmens,false, null,null);
        cards.add(craftmens);
        //----
        List<Production> costTraders = new ArrayList<>();
        costTraders.add(new Production (ResourceEnum.LOOM,1));
        costTraders.add(new Production (ResourceEnum.PAPYRUS,1));
        costTraders.add(new Production (ResourceEnum.GLASS,1));
        List<CardColor> impactedTraders = new ArrayList<>();
        impactedTraders.add(CardColor.YELLOW);
        Card traders =new Card(CardEnum.TRADERS_GUILD,new ComplexReward(new ConditionReward(Reward.VICTORY_POINT,impactedTraders,Side.NEIGHBOURS),1),costTraders,false, null,null);
        cards.add(traders);
        //----
        List<Production> costPhil = new ArrayList<>();
        costPhil.add(new Production(ResourceEnum.CLAY,3));
        costPhil.add(new Production(ResourceEnum.LOOM,1));
        costPhil.add(new Production(ResourceEnum.PAPYRUS,1));
        List<CardColor> impactedPhil = new ArrayList<>();
        impactedPhil.add(CardColor.GREEN);
        Card philosophers = new Card(CardEnum.PHILOSOPHERS_GUILD, new ComplexReward(new ConditionReward(Reward.VICTORY_POINT,impactedPhil,Side.NEIGHBOURS),1),costPhil,false, null, null);
        cards.add(philosophers);

        //--------GREEN------------
        List<Production> costLodge = new ArrayList<>();
        costLodge.add(new Production(ResourceEnum.CLAY,2));
        costLodge.add(new Production(ResourceEnum.LOOM,1));
        costLodge.add(new Production(ResourceEnum.PAPYRUS,1));
        Card lodge = new Card(CardEnum.LODGE, ScientificReward.COMPASS,costLodge,false, null, CardEnum.DISPENSARY);
        cards.add(lodge);
        //----
        List<Production> costObservatory = new ArrayList<>();
        costObservatory.add(new Production(ResourceEnum.ORE,2));
        costObservatory.add(new Production(ResourceEnum.GLASS,1));
        costObservatory.add(new Production(ResourceEnum.LOOM,1));
        Card observatory = new Card(CardEnum.OBSERVATORY, ScientificReward.COG,costObservatory,false, null, CardEnum.LABORATORY);
        cards.add(observatory);


        //-----YELLOW-----
        List<Production> costHaven = new ArrayList<>();
        costHaven.add(new Production(ResourceEnum.LOOM,1));
        costHaven.add(new Production(ResourceEnum.ORE,1));
        costHaven.add(new Production(ResourceEnum.WOOD,1));
        List<CardColor> impactedHaven = new ArrayList<>();
        impactedHaven.add(CardColor.BROWN);
        Card haven = new Card(CardEnum.HAVEN, new ComplexReward(new ConditionReward(Reward.COIN,impactedHaven,Side.ME),1),costHaven,false, null, CardEnum.FORUM);
        cards.add(haven);
        //----
        List<Production> costLight = new ArrayList<>();
        costLight.add(new Production(ResourceEnum.GLASS,1));
        costLight.add(new Production(ResourceEnum.STONE,1));
        List<CardColor> impactedLighthouse = new ArrayList<>();
        impactedLighthouse.add(CardColor.YELLOW);
        Card lighthouse = new Card(CardEnum.LIGHTHOUSE, new ComplexReward(new ConditionReward(Reward.COIN,impactedLighthouse,Side.ME),1),costLight,false, null, CardEnum.CARAVANSERY);
        cards.add(lighthouse);
        //----
        List<Production> costArena = new ArrayList<>();
        costArena.add(new Production(ResourceEnum.ORE,1));
        costArena.add(new Production(ResourceEnum.STONE,2));
        List<CardColor> impactedArena = new ArrayList<>();
        impactedArena.add(CardColor.GREEN);
        Card arena = new Card(CardEnum.ARENA, new ComplexReward(new ConditionReward(Reward.COIN,impactedArena,Side.RIGHT),3),costArena,false, null, CardEnum.DISPENSARY);
        cards.add(arena);


        if(nbPlayers>=3){

            //----RED------
            List<Production> costSiegeWorkshop = new ArrayList<>();
            costSiegeWorkshop.add(new Production(ResourceEnum.CLAY,3));
            costSiegeWorkshop.add(new Production(ResourceEnum.WOOD,1));
            Card  siegeWorkshop = new Card(CardEnum.SIEGE_WORKSHOP, new ClassicReward(Reward.SHIELD,3),costSiegeWorkshop,false, null, CardEnum.LABORATORY);
            cards.add(siegeWorkshop);

            //------BLUE------
            List<Production> costTownHall = new ArrayList<>();
            costTownHall.add(new Production(ResourceEnum.GLASS,1));
            costTownHall.add(new Production(ResourceEnum.ORE,1));
            costTownHall.add(new Production(ResourceEnum.STONE,2));
            Card townHall = new Card(CardEnum.TOWN_HALL, new ClassicReward(Reward.VICTORY_POINT,6), costTownHall,false, null, null);
            cards.add(townHall);
            //----
            List<Production> costPalace = new ArrayList<>();
            costPalace.add(new Production(ResourceEnum.CLAY,1));
            costPalace.add(new Production(ResourceEnum.LOOM,1));
            costPalace.add(new Production(ResourceEnum.ORE,1));
            costPalace.add(new Production(ResourceEnum.PAPYRUS,1));
            costPalace.add(new Production(ResourceEnum.WOOD,1));
            costPalace.add(new Production(ResourceEnum.GLASS,1));
            costPalace.add(new Production(ResourceEnum.STONE,1));
            Card palace = new Card(CardEnum.PALACE, new ClassicReward(Reward.VICTORY_POINT,8), costPalace,false, null, null);
            cards.add(palace);
            //----
            List<Production> costSenate = new ArrayList<>();
            costSenate.add(new Production(ResourceEnum.WOOD,2));
            costSenate.add(new Production(ResourceEnum.ORE,1));
            costSenate.add(new Production(ResourceEnum.STONE,1));
            Card senate = new Card(CardEnum.SENATE, new ClassicReward(Reward.VICTORY_POINT,6), costSenate,false, null, CardEnum.LIBRARY);
            cards.add(senate);

            //----GREEN------
            List<Production> costUniversity = new ArrayList<>();
            costUniversity.add(new Production(ResourceEnum.PAPYRUS,1));
            costUniversity.add(new Production(ResourceEnum.GLASS,1));
            costUniversity.add(new Production(ResourceEnum.WOOD,2));
            Card university = new Card(CardEnum.UNIVERSITY, ScientificReward.TABLET,costUniversity,false, null, CardEnum.LIBRARY);
            cards.add(university);
            //----
            List<Production> costAcademy = new ArrayList<>();
            costAcademy.add(new Production(ResourceEnum.GLASS,1));
            costAcademy.add(new Production(ResourceEnum.STONE,3));
            Card academy = new Card(CardEnum.ACADEMY, ScientificReward.COMPASS,costAcademy,false, null, CardEnum.SCHOOL);
            cards.add(academy);
            //----
            List<Production> costStudy = new ArrayList<>();
            costStudy.add(new Production(ResourceEnum.WOOD,1));
            costStudy.add(new Production(ResourceEnum.PAPYRUS,1));
            costStudy.add(new Production(ResourceEnum.LOOM,1));
            Card study = new Card(CardEnum.STUDY, ScientificReward.COG,costStudy,false, null, CardEnum.SCHOOL);
            cards.add(study);

        }

        if(nbPlayers>=4){
            //----RED------
            List<Production> costCircus = new ArrayList<>();
            costCircus.add(new Production(ResourceEnum.ORE,1));
            costCircus.add(new Production(ResourceEnum.WOOD,3));
            Card circus = new Card(CardEnum.CIRCUS, new ClassicReward(Reward.SHIELD,3),costCircus,false, null, CardEnum.TRAINING_GROUND);
            cards.add(circus);
            //----
            List<Production> costArsenal2 = new ArrayList<>();
            costArsenal2.add(new Production(ResourceEnum.WOOD,2));
            costArsenal2.add(new Production(ResourceEnum.ORE,1));
            costArsenal2.add(new Production(ResourceEnum.LOOM,1));
            Card arsenal2 = new Card(CardEnum.ARSENAL, new ClassicReward(Reward.SHIELD,3),costArsenal2,false, null, null);
            cards.add(arsenal2);

            //--------PURPLE------------
            List<Production> costSpies = new ArrayList<>();
            costSpies.add(new Production(ResourceEnum.CLAY,3));
            costSpies.add(new Production(ResourceEnum.GLASS,1));
            List<CardColor> impactedSpies = new ArrayList<>();
            impactedSpies.add(CardColor.RED);
            Card spies = new Card(CardEnum.SPIES_GUILD, new ComplexReward(new ConditionReward(Reward.VICTORY_POINT,impactedSpies,Side.NEIGHBOURS),1),costSpies,false, null, null);
            cards.add(spies);

            //-------BLUE-------
            List<Production> costGardens2 = new ArrayList<>();
            costGardens2.add(new Production(ResourceEnum.WOOD,1));
            costGardens2.add(new Production(ResourceEnum.CLAY,2));
            Card gardens2 = new Card(CardEnum.GARDENS, new ClassicReward(Reward.VICTORY_POINT,5), costGardens2,false, null, CardEnum.THEATER);
            cards.add(gardens2);

            //----GREEN----
            List<Production> costUniversity2 = new ArrayList<>();
            costUniversity2.add(new Production(ResourceEnum.PAPYRUS,1));
            costUniversity2.add(new Production(ResourceEnum.GLASS,1));
            costUniversity2.add(new Production(ResourceEnum.WOOD,2));
            Card university2 = new Card(CardEnum.UNIVERSITY, ScientificReward.TABLET,costUniversity2,false, null, CardEnum.LIBRARY);
            cards.add(university2);

            //-----YELLOW-----
            List<Production> costHaven2 = new ArrayList<>();
            costHaven2.add(new Production(ResourceEnum.LOOM,1));
            costHaven2.add(new Production(ResourceEnum.ORE,1));
            costHaven2.add(new Production(ResourceEnum.WOOD,1));
            List<CardColor> impactedHaven2 = new ArrayList<>();
            impactedHaven2.add(CardColor.BROWN);
            Card haven2 = new Card(CardEnum.HAVEN, new ComplexReward(new ConditionReward(Reward.COIN,impactedHaven2,Side.ME),1),costHaven2,false, null, CardEnum.FORUM);
            cards.add(haven2);
            //---
            List<Production> costChamber = new ArrayList<>();
            costChamber.add(new Production(ResourceEnum.LOOM,1));
            costChamber.add(new Production(ResourceEnum.ORE,1));
            List<CardColor> impactedChamber = new ArrayList<>();
            impactedChamber.add(CardColor.GREY);
            Card chamber = new Card(CardEnum.CHAMBER_OF_COMMERCE, new ComplexReward(new ConditionReward(Reward.COIN,impactedChamber,Side.ALL),2),costChamber,false, null, null);
            cards.add(chamber);

        }

        if(nbPlayers>=5){

            //----RED------
            List<Production> costCircus2 = new ArrayList<>();
            costCircus2.add(new Production(ResourceEnum.ORE,1));
            costCircus2.add(new Production(ResourceEnum.WOOD,3));
            Card circus2 = new Card(CardEnum.CIRCUS, new ClassicReward(Reward.SHIELD,3),costCircus2,false, null, CardEnum.TRAINING_GROUND);
            cards.add(circus2);
            //----
            List<Production> costSiegeWorkshop2 = new ArrayList<>();
            costSiegeWorkshop2.add(new Production(ResourceEnum.CLAY,3));
            costSiegeWorkshop2.add(new Production(ResourceEnum.WOOD,1));
            Card  siegeWorkshop2 = new Card(CardEnum.SIEGE_WORKSHOP, new ClassicReward(Reward.SHIELD,3),costSiegeWorkshop2,false, null, CardEnum.LABORATORY);
            cards.add(siegeWorkshop2);

            //--------BLUE------------
            List<Production> costTownHall2 = new ArrayList<>();
            costTownHall2.add(new Production(ResourceEnum.GLASS,1));
            costTownHall2.add(new Production(ResourceEnum.ORE,1));
            costTownHall2.add(new Production(ResourceEnum.STONE,2));
            Card townHall2 = new Card(CardEnum.TOWN_HALL, new ClassicReward(Reward.VICTORY_POINT,6), costTownHall2,false, null, null);
            cards.add(townHall2);
            //----
            List<Production> costSenate2 = new ArrayList<>();
            costSenate2.add(new Production(ResourceEnum.WOOD,2));
            costSenate2.add(new Production(ResourceEnum.ORE,1));
            costSenate2.add(new Production(ResourceEnum.STONE,1));
            Card senate2 = new Card(CardEnum.SENATE, new ClassicReward(Reward.VICTORY_POINT,6), costSenate2,false, null, CardEnum.LIBRARY);
            cards.add(senate2);

            //--------PURPLE------------
            List<Production> costShip = new ArrayList<>();
            costShip.add(new Production(ResourceEnum.WOOD,3));
            costShip.add(new Production(ResourceEnum.GLASS,1));
            costShip.add(new Production(ResourceEnum.PAPYRUS,1));
            List<CardColor> impactedShip = new ArrayList<>();
            impactedShip.add(CardColor.BROWN);
            impactedShip.add(CardColor.GREY);
            impactedShip.add(CardColor.PURPLE);
            Card shipowners = new Card(CardEnum.SHIPOWNERS_GUILD, new ComplexReward(new ConditionReward(Reward.VICTORY_POINT,impactedShip,Side.NEIGHBOURS),1),costShip,false, null, null);
            cards.add(shipowners);

            //-----YELLOW-----
            List<Production> costArena2 = new ArrayList<>();
            costArena2.add(new Production(ResourceEnum.ORE,1));
            costArena2.add(new Production(ResourceEnum.STONE,2));
            List<CardColor> impactedArena2 = new ArrayList<>();
            impactedArena2.add(CardColor.GREEN);
            Card arena2 = new Card(CardEnum.ARENA, new ComplexReward(new ConditionReward(Reward.COIN,impactedArena2,Side.RIGHT),3),costArena2,false, null, CardEnum.DISPENSARY);
            cards.add(arena2);

            //----GREEN-----
            List<Production> costStudy2 = new ArrayList<>();
            costStudy2.add(new Production(ResourceEnum.WOOD,1));
            costStudy2.add(new Production(ResourceEnum.PAPYRUS,1));
            costStudy2.add(new Production(ResourceEnum.LOOM,1));
            Card study2 = new Card(CardEnum.STUDY, ScientificReward.COG,costStudy2,false, null, CardEnum.SCHOOL);
            cards.add(study2);

        }

        if(nbPlayers>=6){

            //----RED------
            List<Production> costCircus3 = new ArrayList<>();
            costCircus3.add(new Production(ResourceEnum.ORE,1));
            costCircus3.add(new Production(ResourceEnum.WOOD,3));
            Card circus3 = new Card(CardEnum.CIRCUS, new ClassicReward(Reward.SHIELD,3),costCircus3,false, null, CardEnum.TRAINING_GROUND);
            cards.add(circus3);

            //--------BLUE------------
            List<Production> costPantheon2 = new ArrayList<>();
            costPantheon2.add(new Production(ResourceEnum.CLAY,2));
            costPantheon2.add(new Production(ResourceEnum.ORE,1));
            costPantheon2.add(new Production(ResourceEnum.PAPYRUS,1));
            costPantheon2.add(new Production(ResourceEnum.LOOM,1));
            costPantheon2.add(new Production(ResourceEnum.GLASS,1));
            Card pantheon2 = new Card(CardEnum.PANTHEON, new ClassicReward(Reward.VICTORY_POINT,7), costPantheon2,false, null, CardEnum.ALTAR);
            cards.add(pantheon2);
            //-----
            List<Production> costTownHall3 = new ArrayList<>();
            costTownHall3.add(new Production(ResourceEnum.GLASS,1));
            costTownHall3.add(new Production(ResourceEnum.ORE,1));
            costTownHall3.add(new Production(ResourceEnum.STONE,2));
            Card townHall3 = new Card(CardEnum.TOWN_HALL, new ClassicReward(Reward.VICTORY_POINT,6), costTownHall3,false, null, null);
            cards.add(townHall3);

            //--------PURPLE------------
            List<Production> costScientist = new ArrayList<>();
            costScientist.add(new Production(ResourceEnum.WOOD,2));
            costScientist.add(new Production(ResourceEnum.ORE,2));
            costScientist.add(new Production(ResourceEnum.PAPYRUS,1));
            List<CardColor> impactedScientist = new ArrayList<>();
            impactedScientist.add(CardColor.GREEN);
            impactedScientist.add(CardColor.GREY);
            Card scientist = new Card(CardEnum.SCIENTISTS_GUILD, new ComplexReward(new ConditionReward(Reward.VICTORY_POINT,impactedScientist,Side.LEFT),1),costScientist,false, null, null);
            cards.add(scientist);
            //-----
            List<Production> costBuilders = new ArrayList<>();
            costBuilders.add(new Production(ResourceEnum.STONE,2));
            costBuilders.add(new Production(ResourceEnum.CLAY,2));
            costBuilders.add(new Production(ResourceEnum.GLASS,1));
            List<CardColor> impactedBuilders = new ArrayList<>();
            impactedBuilders.add(CardColor.BROWN);
            impactedBuilders.add(CardColor.GREY);
            Card builders = new Card(CardEnum.BUILDERS_GUILD, new ComplexReward(new ConditionReward(Reward.VICTORY_POINT,impactedBuilders,Side.ALL),1),costBuilders,false, null, null);
            cards.add(builders);

            //--------GREEN------------
            List<Production> costLodge2 = new ArrayList<>();
            costLodge2.add(new Production(ResourceEnum.CLAY,2));
            costLodge2.add(new Production(ResourceEnum.LOOM,1));
            costLodge2.add(new Production(ResourceEnum.PAPYRUS,1));
            Card lodge2 = new Card(CardEnum.LODGE, ScientificReward.COMPASS,costLodge2,false, null, CardEnum.DISPENSARY);
            cards.add(lodge2);

            //-----YELLOW-----
            List<Production> costLight2 = new ArrayList<>();
            costLight2.add(new Production(ResourceEnum.GLASS,1));
            costLight2.add(new Production(ResourceEnum.STONE,1));
            List<CardColor> impactedLighthouse2 = new ArrayList<>();
            impactedLighthouse2.add(CardColor.YELLOW);
            Card lighthouse2 = new Card(CardEnum.LIGHTHOUSE, new ComplexReward(new ConditionReward(Reward.COIN,impactedLighthouse2,Side.ME),1),costLight2,false, null, CardEnum.CARAVANSERY);
            cards.add(lighthouse2);
            //-----
            List<Production> costChamber2 = new ArrayList<>();
            costChamber2.add(new Production(ResourceEnum.LOOM,1));
            costChamber2.add(new Production(ResourceEnum.ORE,1));
            List<CardColor> impactedChamber2 = new ArrayList<>();
            impactedChamber2.add(CardColor.GREY);
            Card chamber2 = new Card(CardEnum.CHAMBER_OF_COMMERCE, new ComplexReward(new ConditionReward(Reward.COIN,impactedChamber2,Side.ALL),2),costChamber2,false, null, null);
            cards.add(chamber2);

        }

        if(nbPlayers==7){

            //--------RED------------
            List<Production> costFortifications2 = new ArrayList<>();
            costFortifications2.add(new Production(ResourceEnum.STONE,1));
            costFortifications2.add(new Production(ResourceEnum.ORE,3));
            Card fortifications2 = new Card(CardEnum.FORTIFICATIONS, new ClassicReward(Reward.SHIELD,3),costFortifications2,false, null, CardEnum.WALLS);
            cards.add(fortifications2);
            //----
            List<Production> costArsenal2 = new ArrayList<>();
            costArsenal2.add(new Production(ResourceEnum.WOOD,2));
            costArsenal2.add(new Production(ResourceEnum.ORE,1));
            costArsenal2.add(new Production(ResourceEnum.LOOM,1));
            Card arsenal2 = new Card(CardEnum.ARSENAL, new ClassicReward(Reward.SHIELD,3),costArsenal2,false, null, null);
            cards.add(arsenal2);

            //----BLUE-----
            List<Production> costPalace2 = new ArrayList<>();
            costPalace2.add(new Production(ResourceEnum.CLAY,1));
            costPalace2.add(new Production(ResourceEnum.LOOM,1));
            costPalace2.add(new Production(ResourceEnum.ORE,1));
            costPalace2.add(new Production(ResourceEnum.PAPYRUS,1));
            costPalace2.add(new Production(ResourceEnum.WOOD,1));
            costPalace2.add(new Production(ResourceEnum.GLASS,1));
            costPalace2.add(new Production(ResourceEnum.STONE,1));
            Card palace2 = new Card(CardEnum.PALACE, new ClassicReward(Reward.VICTORY_POINT,8), costPalace2,false, null, null);
            cards.add(palace2);

            //----GREEN-----
            List<Production> costAcademy2 = new ArrayList<>();
            costAcademy2.add(new Production(ResourceEnum.GLASS,1));
            costAcademy2.add(new Production(ResourceEnum.STONE,3));
            Card academy2 = new Card(CardEnum.ACADEMY, ScientificReward.COMPASS,costAcademy2,false, null, CardEnum.SCHOOL);
            cards.add(academy2);
            //----
            List<Production> costObservatory2 = new ArrayList<>();
            costObservatory2.add(new Production(ResourceEnum.ORE,2));
            costObservatory2.add(new Production(ResourceEnum.GLASS,1));
            costObservatory2.add(new Production(ResourceEnum.LOOM,1));
            Card observatory2 = new Card(CardEnum.OBSERVATORY, ScientificReward.COG,costObservatory2,false, null, CardEnum.LABORATORY);
            cards.add(observatory2);

            //-----YELLOW-----
            List<Production> costArena3 = new ArrayList<>();
            costArena3.add(new Production(ResourceEnum.ORE,1));
            costArena3.add(new Production(ResourceEnum.STONE,2));
            List<CardColor> impactedArena3 = new ArrayList<>();
            impactedArena3.add(CardColor.GREEN);
            Card arena3 = new Card(CardEnum.ARENA, new ComplexReward(new ConditionReward(Reward.COIN,impactedArena3,Side.RIGHT),3),costArena3,false, null, CardEnum.DISPENSARY);
            cards.add(arena3);

            //-----PURPLE-----
            List<Production> costStrat = new ArrayList<>();
            costStrat.add(new Production(ResourceEnum.ORE,2));
            costStrat.add(new Production(ResourceEnum.STONE,1));
            costStrat.add(new Production(ResourceEnum.LOOM,1));
            List<CardColor> impactedStrat = new ArrayList<>();
            impactedStrat.add(CardColor.RED);
            impactedStrat.add(CardColor.YELLOW);
            Card strategist = new Card(CardEnum.STRATEGISTS_GUILD, new ComplexReward(new ConditionReward(Reward.VICTORY_POINT,impactedStrat,Side.RIGHT),1),costStrat,false, null, null);
            cards.add(strategist);

        }


        return cards;

    }

    /**
     * Initializes the list of wonders
     *
     * @return the list of wonders
     */
    public static List<Wonder> createWonder(){
        List<Wonder> wonders = new ArrayList<>();

        /* The Colossus of Rhodes */
        List<WonderStage> rhodesStages = new ArrayList<>();
        /* Rhodes - Stage 1 */
        List<Production> costRhodes1 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesRhodes1 = new ArrayList<>();
        costRhodes1.add(new Production(ResourceEnum.WOOD, 2));
        advantagesRhodes1.add(new ClassicReward(Reward.VICTORY_POINT,3));
        WonderStage rhodesStage1 = new WonderStage(costRhodes1,advantagesRhodes1,1);
        rhodesStages.add(rhodesStage1);
        /* Rhodes - Stage 2 */
        List<Production> costRhodes2 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesRhodes2 = new ArrayList<>();
        costRhodes2.add(new Production(ResourceEnum.CLAY, 3));
        advantagesRhodes2.add(new ClassicReward(Reward.SHIELD,2));
        WonderStage rhodesStage2 = new WonderStage(costRhodes2,advantagesRhodes2,2);
        rhodesStages.add(rhodesStage2);
        /* Rhodes - Stage 3 */
        List<Production> costRhodes3 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesRhodes3 = new ArrayList<>();
        costRhodes3.add(new Production(ResourceEnum.ORE, 4));
        advantagesRhodes3.add(new ClassicReward(Reward.VICTORY_POINT,7));
        WonderStage rhodesStage3 = new WonderStage(costRhodes3,advantagesRhodes3,3);
        rhodesStages.add(rhodesStage3);
        Wonder rhodes = new Wonder(WonderEnum.RHODES, ResourceEnum.ORE,rhodesStages);
        wonders.add(rhodes);

        /* ---------------------------------------------------- */

        /* The Pyramids of Giza */
        List<WonderStage> gizehStages = new ArrayList<>();
        /* Giza - Stage 1 */
        List<Production> costGizeh1 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesGizeh1 = new ArrayList<>();
        costGizeh1.add(new Production(ResourceEnum.STONE, 2));
        advantagesGizeh1.add(new ClassicReward(Reward.VICTORY_POINT,3));
        WonderStage gizehStage1 = new WonderStage(costGizeh1,advantagesGizeh1,1);
        gizehStages.add(gizehStage1);
        /* Giza - Stage 2 */
        List<Production> costGizeh2 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesGizeh2 = new ArrayList<>();
        costGizeh2.add(new Production(ResourceEnum.WOOD, 3));
        advantagesGizeh2.add(new ClassicReward(Reward.VICTORY_POINT,5));
        WonderStage gizehStage2 = new WonderStage(costGizeh2,advantagesGizeh2,2);
        gizehStages.add(gizehStage2);
        /* Giza - Stage 3 */
        List<Production> costGizeh3 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesGizeh3 = new ArrayList<>();
        costGizeh3.add(new Production(ResourceEnum.STONE, 4));
        advantagesGizeh3.add(new ClassicReward(Reward.VICTORY_POINT,7));
        WonderStage gizehStage3 = new WonderStage(costGizeh3,advantagesGizeh3,3);
        gizehStages.add(gizehStage3);
        Wonder gizeh = new Wonder(WonderEnum.GIZEH, ResourceEnum.STONE,gizehStages);
        wonders.add(gizeh);

        /* ---------------------------------------------------- */

        /* The Temple of Artemis in Ephesus */
        List<WonderStage> epheseStages = new ArrayList<>();
        /* Ephesus - Stage 1 */
        List<Production> costEphese1 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesEphese1 = new ArrayList<>();
        costEphese1.add(new Production(ResourceEnum.STONE, 2));
        advantagesEphese1.add(new ClassicReward(Reward.VICTORY_POINT,3));
        WonderStage epheseStage1 = new WonderStage(costEphese1,advantagesEphese1,1);
        epheseStages.add(epheseStage1);
        /* Ephesus - Stage 2 */
        List<Production> costEphese2 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesEphese2 = new ArrayList<>();
        costEphese2.add(new Production(ResourceEnum.WOOD, 2));
        advantagesEphese2.add(new ClassicReward(Reward.COIN,9));
        WonderStage epheseStage2 = new WonderStage(costEphese2,advantagesEphese2,2);
        epheseStages.add(epheseStage2);
        /* Ephesus - Stage 3 */
        List<Production> costEphese3 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesEphese3 = new ArrayList<>();
        costEphese3.add(new Production(ResourceEnum.PAPYRUS, 2));
        advantagesEphese3.add(new ClassicReward(Reward.VICTORY_POINT,7));
        WonderStage epheseStage3 = new WonderStage(costEphese3,advantagesEphese3,3);
        epheseStages.add(epheseStage3);
        Wonder ephese = new Wonder(WonderEnum.EPHESE, ResourceEnum.PAPYRUS,epheseStages);
        wonders.add(ephese);

        /* ---------------------------------------------------- */

        /* The Lighthouse of Alexandria */
        List<WonderStage> alexandriaStages = new ArrayList<>();
        /* Alexandria - Stage 1 */
        List<Production> costAlexandria1 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesAlexandria1 = new ArrayList<>();
        costAlexandria1.add(new Production(ResourceEnum.STONE, 2));
        advantagesAlexandria1.add(new ClassicReward(Reward.VICTORY_POINT,3));
        WonderStage alexandriaStage1 = new WonderStage(costAlexandria1,advantagesAlexandria1,1);
        alexandriaStages.add(alexandriaStage1);
        /* Alexandria - Stage 2 */
        // TODO: Each turn, the card produces a unit of one of the four raw materials (Clay, Stone, Wood, Ore), of the player's choice and these resources cannot be bought by neighboring cities
        // In the meantime, we decided to assign the rewards of the first stage for the second stage:
        List<Production> costAlexandria2 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesAlexandria2 = new ArrayList<>();
        costAlexandria2.add(new Production(ResourceEnum.STONE, 2));
        advantagesAlexandria2.add(new ClassicReward(Reward.VICTORY_POINT,3));
        WonderStage alexandriaStage2 = new WonderStage(costAlexandria2,advantagesAlexandria2,2);
        alexandriaStages.add(alexandriaStage2);
        /* Alexandria - Stage 3 */
        List<Production> costAlexandria3 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesAlexandria3 = new ArrayList<>();
        costAlexandria3.add(new Production(ResourceEnum.GLASS, 2));
        advantagesAlexandria3.add(new ClassicReward(Reward.VICTORY_POINT,7));
        WonderStage alexandriaStage3 = new WonderStage(costAlexandria3,advantagesAlexandria3,3);
        alexandriaStages.add(alexandriaStage3);
        Wonder alexandria = new Wonder(WonderEnum.ALEXANDRIA, ResourceEnum.GLASS,alexandriaStages);
        wonders.add(alexandria);

        /* ---------------------------------------------------- */

        /* Hanging Gardens of Babylon */
        List<WonderStage> babylonStages = new ArrayList<>();
        /* Babylon - Stage 1 */
        List<Production> costBabylon1 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesBabylon1 = new ArrayList<>();
        costBabylon1.add(new Production(ResourceEnum.CLAY, 2));
        advantagesBabylon1.add(new ClassicReward(Reward.VICTORY_POINT,3));
        WonderStage babylonStage1 = new WonderStage(costBabylon1,advantagesBabylon1,1);
        babylonStages.add(babylonStage1);
        /* Babylon - Stage 2 */
        // TODO: The player gains an extra scientific symbol of his of her choice. The choice of the symbol is made at the end of the game and not when the Guild is built
        // In the meantime, we decided to assign the rewards of the first stage for the second stage:
        List<Production> costBabylon2 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesBabylon2 = new ArrayList<>();
        costBabylon2.add(new Production(ResourceEnum.CLAY, 2));
        advantagesBabylon2.add(new ClassicReward(Reward.VICTORY_POINT,3));
        WonderStage babylonStage2 = new WonderStage(costBabylon2,advantagesBabylon2,2);
        babylonStages.add(babylonStage2);
        /* Babylon - Stage 3 */
        List<Production> costBabylon3 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesBabylon3 = new ArrayList<>();
        costBabylon3.add(new Production(ResourceEnum.CLAY, 4));
        advantagesBabylon3.add(new ClassicReward(Reward.VICTORY_POINT,7));
        WonderStage babylonStage3 = new WonderStage(costBabylon3,advantagesBabylon3,3);
        babylonStages.add(babylonStage3);
        Wonder babylon = new Wonder(WonderEnum.BABYLON, ResourceEnum.CLAY,babylonStages);
        wonders.add(babylon);

        /* ---------------------------------------------------- */

        /* The Statue of Zeus in Olympia */
        List<WonderStage> olympiaStages = new ArrayList<>();
        /* Olympia - Stage 1 */
        List<Production> costOlympia1 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesOlympia1 = new ArrayList<>();
        costOlympia1.add(new Production(ResourceEnum.WOOD, 2));
        advantagesOlympia1.add(new ClassicReward(Reward.VICTORY_POINT,3));
        WonderStage olympiaStage1 = new WonderStage(costOlympia1,advantagesOlympia1,1);
        olympiaStages.add(olympiaStage1);
        /* Olympia - Stage 2 */
        // TODO: Once per age, a player can construct a building from his of her hand for free
        // In the meantime, we decided to assign the rewards of the first stage for the second stage:
        List<Production> costOlympia2 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesOlympia2 = new ArrayList<>();
        costOlympia2.add(new Production(ResourceEnum.WOOD, 2));
        advantagesOlympia2.add(new ClassicReward(Reward.VICTORY_POINT,3));
        WonderStage olympiaStage2 = new WonderStage(costOlympia2,advantagesOlympia2,2);
        olympiaStages.add(olympiaStage2);
        /* Olympia - Stage 3 */
        List<Production> costOlympia3 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesOlympia3 = new ArrayList<>();
        costOlympia3.add(new Production(ResourceEnum.ORE, 2));
        advantagesOlympia3.add(new ClassicReward(Reward.VICTORY_POINT,7));
        WonderStage olympiaStage3 = new WonderStage(costOlympia3,advantagesOlympia3,3);
        olympiaStages.add(olympiaStage3);
        Wonder olympia = new Wonder(WonderEnum.OLYMPIA, ResourceEnum.WOOD,olympiaStages);
        wonders.add(olympia);

        /* ---------------------------------------------------- */

        /* The Mausoleum of Halicarnassus */
        List<WonderStage> halicarnassusStages = new ArrayList<>();
        /* Halicarnassus - Stage 1 */
        List<Production> costHalicarnassus1 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesHalicarnassus1 = new ArrayList<>();
        costHalicarnassus1.add(new Production(ResourceEnum.CLAY, 2));
        advantagesHalicarnassus1.add(new ClassicReward(Reward.VICTORY_POINT,3));
        WonderStage halicarnassusStage1 = new WonderStage(costHalicarnassus1,advantagesHalicarnassus1,1);
        halicarnassusStages.add(halicarnassusStage1);
        /* Halicarnassus - Stage 2 */
        // TODO: The player can look at all cards discarded since the beginning of the game, pick one and build it for free
        // In the meantime, we decided to assign the rewards of the first stage for the second stage:
        List<Production> costHalicarnassus2 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesHalicarnassus2 = new ArrayList<>();
        costHalicarnassus2.add(new Production(ResourceEnum.CLAY, 2));
        advantagesHalicarnassus2.add(new ClassicReward(Reward.VICTORY_POINT,3));
        WonderStage halicarnassusStage2 = new WonderStage(costHalicarnassus2,advantagesHalicarnassus2,2);
        halicarnassusStages.add(halicarnassusStage2);
        /* Halicarnassus - Stage 3 */
        List<Production> costHalicarnassus3 = new ArrayList<>();
        List<RewardInterface<Reward>> advantagesHalicarnassus3 = new ArrayList<>();
        costHalicarnassus3.add(new Production(ResourceEnum.LOOM, 2));
        advantagesHalicarnassus3.add(new ClassicReward(Reward.VICTORY_POINT,7));
        WonderStage halicarnassusStage3 = new WonderStage(costHalicarnassus3,advantagesHalicarnassus3,3);
        halicarnassusStages.add(halicarnassusStage3);
        Wonder halicarnassus = new Wonder(WonderEnum.HALICARNASSUS, ResourceEnum.LOOM,halicarnassusStages);
        wonders.add(halicarnassus);

        /* ---------------------------------------------------- */

        return wonders;

    }
}
