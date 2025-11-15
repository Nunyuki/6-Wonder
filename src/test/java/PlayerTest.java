import game.Initialization;
import game.Player;
import game.SevenWonders;
import game.Side;
import game.card.Card;
import game.card.CardColor;
import game.card.CardEnum;
import game.resource.Production;
import game.resource.ResourceEnum;
import game.reward.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

public class PlayerTest {

    private final List<Card> cardAge1 = Initialization.createCardAge1(2);
    private final List<Card> cardAge2 = Initialization.createCardAge2(2);
    @Test
    public void testAddVictoryPoints() {
        Player p = new Player("game.Player 1");
        p.addVictoryPoints(3);
        Assertions.assertEquals(3, p.getVictoryPoints());
    }

    @Test
    public void testAddCoins() {
        Player p = new Player("game.Player 1");
        p.addCoins(3);
        Assertions.assertEquals(3, p.getCoins());
    }

    @Test
    public void testAddShields() {
        Player p = new Player("game.Player 1");
        p.addShields(3);
        Assertions.assertEquals(3, p.getShields());
    }

    @Test
    public void testAddCardToHand() {
        Player p = new Player("game.Player 1");
        Card c = cardAge1.get(0); // LUMBER YARD
        p.getHand().add(c);
        Assertions.assertTrue(p.getHand().isInHand(c));
    }

    @Test
    public void testAddResources() {
        Player p = new Player("game.Player 1");
        p.setProduction();
        p.addResources(ResourceEnum.CLAY, 1);
        Assertions.assertEquals(1, p.getResourceQuantity(ResourceEnum.CLAY));
    }

    @Test
    public void testAddScientificRewards() {
        Player p = new Player("game.Player 1");
        p.setScientificRewards();
        p.addScientificRewards(ScientificReward.COG);
        Assertions.assertEquals(1, p.getScientificRewards().get(ScientificReward.COG));
    }

    @Test
    public void testCheckResources() {
        Player p = new Player("game.Player 1");
        p.setProduction();
        Assertions.assertFalse(p.checkResources(ResourceEnum.CLAY, 1));
    }

    @Test
    public void testCheckResourcesWithResources() {
        Player p = new Player("game.Player 1");
        p.setProduction();
        p.addResources(ResourceEnum.CLAY,1);
        Assertions.assertTrue(p.checkResources(ResourceEnum.CLAY, 1));
    }

    @Test
    public void testSellCardTrue() {
        Player p = new Player("game.Player 1");
        Card c = cardAge1.get(0); // LUMBER YARD
        p.getHand().add(c);
        Assertions.assertTrue(p.sellCard(c));
        Assertions.assertEquals(3, p.getCoins());
        Assertions.assertFalse(p.getHand().isInHand(c));
    }

    @Test
    public void testSellCardFalse() {
        Player p = new Player("game.Player 1");
        Card c = cardAge1.get(0); // LUMBER YARD
        Assertions.assertFalse(p.sellCard(c));
    }

    @Test
    public void testBuildCardFreeCard() {
        Player p = new Player("game.Player 1");
        p.setProduction();
        Card c = cardAge1.get(0); // LUMBER YARD
        Assertions.assertTrue(p.buildCard(c,false));
        Assertions.assertFalse(p.getHand().isInHand(c));
        Assertions.assertTrue(p.isInPlayedCards(CardEnum.LUMBER_YARD));
        Assertions.assertEquals(1, p.getResourceQuantity(ResourceEnum.WOOD));
    }

    @Test
    public void testBuildCardWithEnoughCoins() {
        Player p = new Player("game.Player 1");
        p.setProduction();
        p.addCoins(1);
        Card c = cardAge2.get(0); // SAWMILL
        p.getHand().add(c);
        Assertions.assertTrue(p.buildCard(c,false));
        Assertions.assertFalse(p.getHand().isInHand(c));
        Assertions.assertTrue(p.isInPlayedCards(CardEnum.SAWMILL));
        Assertions.assertEquals(2, p.getResourceQuantity(ResourceEnum.WOOD));
    }

    @Test
    public void testBuildCardWithNotEnoughCoins() {
        Player p = new Player("game.Player 1");
        p.setProduction();
        Card c = cardAge2.get(0); // SAWMILL
        p.getHand().add(c);
        Assertions.assertTrue(c.getCost_coins());
        Assertions.assertFalse(p.buildCard(c,false));
        Assertions.assertTrue(p.getHand().isInHand(c));
        Assertions.assertFalse(p.isInPlayedCards(CardEnum.SAWMILL));
        Assertions.assertNotEquals(2, p.getResourceQuantity(ResourceEnum.WOOD));
    }

    @Test
    public void testBuildCardNotEnoughResources() {
        Player p = new Player("game.Player 1");
        p.setProduction();
        Card c = cardAge1.get(7); // STOCKADE
        p.getHand().add(c);
        Assertions.assertTrue(!(c.getCost_coins()) && c.getCost()!=null);
        Assertions.assertFalse(p.buildCard(c,false));
        Assertions.assertTrue(p.getHand().isInHand(c));
        Assertions.assertFalse(p.isInPlayedCards(CardEnum.STOCKADE));
        Assertions.assertNotEquals(1, p.getShields());
    }

    @Test
    public void testBuildCardWithEnoughResources() {
        Player p = new Player("game.Player 1");
        p.setProduction();
        Card c = cardAge1.get(7); // STOCKADE
        p.getHand().add(c);
        p.addResources(ResourceEnum.WOOD, 1);
        Assertions.assertTrue(!(c.getCost_coins()) && c.getCost()!=null);
        Assertions.assertTrue(p.buildCard(c,false));
        Assertions.assertFalse(p.getHand().isInHand(c));
        Assertions.assertTrue(p.isInPlayedCards(CardEnum.STOCKADE));
        Assertions.assertEquals(1, p.getShields());
    }

    @Test
    public void testBuildCardCostCoin(){
        Player p = new Player("game.Player 1");
        p.addCoins(3);
        Card c = cardAge2.get(0); // SAWMILL
        p.buildCard(c,false);
        Assertions.assertEquals(2, p.getCoins());
    }

    @Test
    public void testBuildCardFree(){
        Player p = new Player("game.Player 1");
        p.addPlayedCard(CardEnum.PAWNSHOP);
        List<Production> costStatue = new ArrayList<>();
        costStatue.add(new Production(ResourceEnum.WOOD,1));
        costStatue.add(new Production(ResourceEnum.ORE,2));
        Card c = new Card(CardEnum.STATUE, new ClassicReward(Reward.VICTORY_POINT,4), costStatue,false, null, CardEnum.PAWNSHOP);
        Assertions.assertEquals(p.getResourceQuantity(ResourceEnum.WOOD), 0);
        Assertions.assertEquals(p.getResourceQuantity(ResourceEnum.ORE), 0);
        p.buildCard(c,false);
        Assertions.assertTrue(p.isInPlayedCards(CardEnum.STATUE));
    }

    @Test
    public void testBuildStageWithNotEnoughResources() {
        SevenWonders sw = new SevenWonders();
        Player p = new Player("game.Player 1");
        p.setProduction();
        p.setWonder(sw.getWonderList().get(0));
        Card c = cardAge2.get(0); // SAWMILL
        Assertions.assertFalse(p.buildStage(c,false));
        Assertions.assertNotEquals(3, p.getVictoryPoints());
    }

    @Test
    public void testBuildStageWithEnoughResources() {
        SevenWonders sw = new SevenWonders();
        Player p = new Player("game.Player 1");
        p.setProduction();
        p.setWonder(sw.getWonderList().get(0));
        p.addResources(ResourceEnum.WOOD, 2);
        Card c = cardAge2.get(0); // SAWMILL
        Assertions.assertTrue(p.buildStage(c,false));
        Assertions.assertEquals(3, p.getVictoryPoints());
    }

    @Test
    public void testBuildPurpleCardWithOneColor() {
        SevenWonders sw = new SevenWonders();
        sw.addPlayer("game.Player 1");
        sw.addPlayer("game.Player 2");
        sw.addPlayer("game.Player 3");
        Player me = sw.getPlayers().get(0);
        Player right = sw.getPlayers().get(1);
        Player left = sw.getPlayers().get(2);
        me.setGame(sw);
        right.setGame(sw);
        left.setGame(sw);
        right.addPlayedCard(CardEnum.TIMBER_YARD);
        left.addPlayedCard(CardEnum.EXCAVATION,CardEnum.CLAY_POOL);
        List<CardColor> impacted = new ArrayList<>();
        impacted.add(CardColor.BROWN);
        Card c =new Card(CardEnum.WORKERS_GUILD,new ComplexReward(new ConditionReward(Reward.VICTORY_POINT,impacted, Side.NEIGHBOURS),1),null,false, null,null);
        Assertions.assertTrue(me.buildCard(c,false));
        Assertions.assertEquals(3, me.getVictoryPoints());
    }

    @Test
    public void testBuildPurpleCardWithMultipleColors() {
        SevenWonders sw = new SevenWonders();
        sw.addPlayer("game.Player 1");
        Player me = sw.getPlayers().get(0);
        me.setGame(sw);
        me.addPlayedCard(CardEnum.TIMBER_YARD, CardEnum.PRESS,CardEnum.VINEYARD,CardEnum.EAST_TRADING_POST);
        List<CardColor> impacted = new ArrayList<>();
        impacted.add(CardColor.BROWN);
        impacted.add(CardColor.GREY);
        impacted.add(CardColor.PURPLE);
        Card c =new Card(CardEnum.SHIPOWNERS_GUILD,new ComplexReward(new ConditionReward(Reward.VICTORY_POINT,impacted,Side.ME),1),null,false, null,null);
        Assertions.assertTrue(me.buildCard(c,false));
        Assertions.assertEquals(2, me.getVictoryPoints());
    }

    @Test
    public void testBuildPurpleCardWithMultipleColorsAndAll() {
        SevenWonders sw = new SevenWonders();
        sw.addPlayer("game.Player 1");
        sw.addPlayer("game.Player 2");
        sw.addPlayer("game.Player 3");
        Player me = sw.getPlayers().get(0);
        Player right = sw.getPlayers().get(1);
        Player left = sw.getPlayers().get(2);
        me.setGame(sw);
        right.setGame(sw);
        left.setGame(sw);
        me.addPlayedCard(CardEnum.TIMBER_YARD, CardEnum.PRESS,CardEnum.SCHOOL,CardEnum.SPIES_GUILD);
        right.addPlayedCard(CardEnum.LOOM,CardEnum.TRADERS_GUILD);
        left.addPlayedCard(CardEnum.LUMBER_YARD,CardEnum.WALLS);
        List<CardColor> impacted = new ArrayList<>();
        impacted.add(CardColor.BROWN);
        impacted.add(CardColor.GREY);
        impacted.add(CardColor.PURPLE);
        Card c =new Card(CardEnum.SHIPOWNERS_GUILD,new ComplexReward(new ConditionReward(Reward.VICTORY_POINT,impacted,Side.ALL),2),null,false, null,null);
        Assertions.assertTrue(me.buildCard(c,false));
        Assertions.assertEquals(12, me.getVictoryPoints());
    }

    @Test
    public void testBuildYellowCardOnMe() {
        SevenWonders sw = new SevenWonders();
        sw.addPlayer("game.Player 1"); // the player has 3 coins to start
        Player me = sw.getPlayers().get(0);
        me.setGame(sw);
        me.addPlayedCard(CardEnum.TIMBER_YARD, CardEnum.PRESS,CardEnum.VINEYARD,CardEnum.EAST_TRADING_POST);
        List<CardColor> impacted = new ArrayList<>();
        impacted.add(CardColor.YELLOW);
        Card c =new Card(CardEnum.LIGHTHOUSE,new ComplexReward(new ConditionReward(Reward.COIN,impacted,Side.ME),1),null,false, null,null);
        Assertions.assertTrue(me.buildCard(c,false));
        Assertions.assertEquals( 5, me.getCoins()); // 3 + 2 =5
    }

    @Test
    public void testBuildYellowCardAll() {
        SevenWonders sw = new SevenWonders();
        sw.addPlayer("game.Player 1");
        sw.addPlayer("game.Player 2");
        sw.addPlayer("game.Player 3");
        Player me = sw.getPlayers().get(0);
        Player right = sw.getPlayers().get(1);
        Player left = sw.getPlayers().get(2);
        me.setGame(sw);
        right.setGame(sw);
        left.setGame(sw);
        me.addPlayedCard(CardEnum.TIMBER_YARD, CardEnum.PRESS,CardEnum.SCHOOL,CardEnum.SPIES_GUILD);
        right.addPlayedCard(CardEnum.LOOM,CardEnum.TRADERS_GUILD);
        left.addPlayedCard(CardEnum.LUMBER_YARD,CardEnum.WALLS);
        List<CardColor> impacted = new ArrayList<>();
        impacted.add(CardColor.BROWN);
        Card c =new Card(CardEnum.LIGHTHOUSE,new ComplexReward(new ConditionReward(Reward.COIN,impacted,Side.ALL),2),null,false, null,null);
        Assertions.assertTrue(me.buildCard(c,false));
        Assertions.assertEquals(7, me.getCoins());
    }

    @Test
    public void testBuildYellowCardClassic() {
        SevenWonders sw = new SevenWonders();
        sw.addPlayer("game.Player 1"); // the player has 3 coins to start
        Player me = sw.getPlayers().get(0);
        me.setGame(sw);
        Card c = new Card(CardEnum.HAVEN, new ClassicReward(Reward.COIN,5),null,false, null, CardEnum.FORUM);
        Assertions.assertTrue(me.buildCard(c,false));
        Assertions.assertEquals( 8, me.getCoins()); // 3 + 5 =3
    }
    @Test
    public void testBuildPurpleCardWithOneColorAnd2Players() {
        SevenWonders sw = new SevenWonders();
        sw.addPlayer("game.Player 1");
        sw.addPlayer("game.Player 2");
        Player me = sw.getPlayers().get(0);
        Player right = sw.getPlayers().get(1);
        me.setGame(sw);
        right.setGame(sw);
        right.addPlayedCard(CardEnum.TIMBER_YARD,CardEnum.LUMBER_YARD,CardEnum.CLAY_POOL);
        List<CardColor> impacted = new ArrayList<>();
        impacted.add(CardColor.BROWN);
        Card c =new Card(CardEnum.WORKERS_GUILD,new ComplexReward(new ConditionReward(Reward.VICTORY_POINT,impacted,Side.NEIGHBOURS),1),null,false, null,null);
        Assertions.assertTrue(me.buildCard(c,false));
        Assertions.assertEquals(3, me.getVictoryPoints());
    }

    @Test
    public void testNeedResourceWithSufficientResources(){
        // Test case where player has sufficient resources
        Player p = new Player("game.Player 1");
        p.setProduction();
        p.addResources(ResourceEnum.WOOD, 1);
        p.addResources(ResourceEnum.CLAY, 1);
        Card c = cardAge2.get(2); // CLAY POOL
        Production need = p.needResource(c.getCost());
        Assertions.assertNull(need);
    }
    @Test
    public void testNeedResourceWithNeedResources2() {
        // Test case where player has sufficient resources
        Player p = new Player("game.Player 1");
        p.setProduction();
        p.addResources(ResourceEnum.WOOD, 1);
        p.addResources(ResourceEnum.CLAY, 1);
        Card c = cardAge1.get(10);
        Production need = p.needResource(c.getCost());
        Assertions.assertNotNull(need);
    }
    @Test
    public void testCountScientificPoints(){
        Player p1 = new Player("P1");
        p1.setScientificRewards();
        // Two COG, so 4 points
        p1.addScientificRewards(ScientificReward.COG);
        p1.addScientificRewards(ScientificReward.COG);
        // Four COMPASS, so 16 points
        p1.addScientificRewards(ScientificReward.COMPASS);
        p1.addScientificRewards(ScientificReward.COMPASS);
        p1.addScientificRewards(ScientificReward.COMPASS);
        p1.addScientificRewards(ScientificReward.COMPASS);
        // Three TABLET, so 9 points
        p1.addScientificRewards(ScientificReward.TABLET);
        p1.addScientificRewards(ScientificReward.TABLET);
        p1.addScientificRewards(ScientificReward.TABLET);
        // AlL together we can make two triplets so 7*2=14 points
        // 4 + 16 + 9 + 14 = 43
        assertEquals(43, p1.countScientificPoints());
    }
}
