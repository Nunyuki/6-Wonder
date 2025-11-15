import game.Age;
import game.Initialization;
import game.Player;
import game.SevenWonders;
import game.card.Card;
import game.card.CardEnum;
import game.card.Hand;
import game.resource.Production;
import game.resource.ResourceEnum;
import game.reward.ScientificReward;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SevenWondersTest {

    @Test
    public void testCountCoinsPoint(){
        SevenWonders sw = new SevenWonders();
        Player p = new Player("Name");
        p.addCoins(11);
        // The player has 11 coins, for every three coins they gain 1 VP, so here they should win 3 points
        assertEquals(3, sw.countCoinsPoint(p));
        p.addCoins(1);
        // Now the player has 12 coins, so he should win 4 points
        assertEquals(4, sw.countCoinsPoint(p));
    }

    @Test
    public void testFindWinner(){
        SevenWonders sw = new SevenWonders();
        sw.addPlayer("P1");
        sw.addPlayer("P2");
        sw.getPlayers().get(0).addVictoryPoints(10);
        sw.getPlayers().get(1).addVictoryPoints(5);
        assertEquals("P1", sw.findWinner().getName());
    }

    @Test
    public void testDistributeCards(){
        SevenWonders sw = new SevenWonders();
        sw.addPlayer("P1");
        sw.setAge(new Age(1, Initialization.createCardAge1(2),1));
        int nbCards = sw.getAge().getCards().size();
        sw.distributeCards();
        Player p = sw.getPlayers().get(0);
        // After using distributeCards the player should have 7 cards
        assertEquals(7, p.getHand().getHand().size());
        // Since 7 cards have been distributed, seven have been removed
        assertEquals(nbCards-7, sw.getAge().getCards().size());
    }

    @Test
    public void testResetAllHands(){
        SevenWonders sw = new SevenWonders();
        sw.addPlayer("P1");
        sw.addPlayer("P2");
        sw.setAge(new Age(1,Initialization.createCardAge1(2),1));
        sw.distributeCards();
        sw.resetAllHands();
        Player p1 = sw.getPlayers().get(0);
        Player p2 = sw.getPlayers().get(1);
        assertEquals(0, p1.getHand().getHand().size());
        assertEquals(0, p2.getHand().getHand().size());
    }

    @Test
    public void testChangeAge(){
        SevenWonders sw = new SevenWonders();
        sw.addPlayer("game.Player 1");
        sw.addPlayer("game.Player 2");
        sw.setAge(new Age(1,Initialization.createCardAge1(2),1));
        assertEquals(14, sw.getAge().getCards().size());
        assertEquals(1, sw.getAge().getNum());
        assertEquals(1, sw.getAge().getPVReward());
        sw.changeAge();
        assertEquals(2, sw.getAge().getNum());
        assertEquals(3, sw.getAge().getPVReward());
        assertEquals(14, sw.getAge().getCards().size());
        sw.changeAge();
        assertEquals(14, sw.getAge().getCards().size());
        assertEquals(3, sw.getAge().getNum());
        assertEquals(5, sw.getAge().getPVReward());
    }

    @Test
    public void testBattle(){
        SevenWonders sw = new SevenWonders();
        sw.addPlayer("P1");
        sw.addPlayer("P2");
        sw.addPlayer("P3");
        sw.setAge(new Age(1,Initialization.createCardAge1(3),1));
        sw.getPlayers().get(0).addShields(15);
        sw.getPlayers().get(1).addShields(10);
        sw.getPlayers().get(2).addShields(5);
        sw.battle();
        // Since we are in the Game.Age I, each winner is rewarded 1 VP
        // P1 won two conflicts, so he won 2 VP
        assertEquals(2, sw.getPlayers().get(0).getVictoryPoints());
        // P2 won 1 and lost 1, so he didn't win any VP
        assertEquals(0, sw.getPlayers().get(1).getVictoryPoints());
        // P3 lost 2 so he lost 2 VP
        assertEquals(-2, sw.getPlayers().get(2).getVictoryPoints());
    }

    @Test
    public void testBattleWithTwoPlayers(){
        SevenWonders sw = new SevenWonders();
        sw.addPlayer("P1");
        sw.addPlayer("P2");
        sw.setAge(new Age(1,Initialization.createCardAge1(2),1));
        sw.getPlayers().get(0).addShields(15);
        sw.getPlayers().get(1).addShields(10);
        sw.battle();
        // Since we are in the Game.Age I, each winner is rewarded 1 VP
        // P1 won one conflict, so he won 1 VP
        assertEquals(1, sw.getPlayers().get(0).getVictoryPoints());
        // P2 lost 1, so he lost 1 VP
        assertEquals(-1, sw.getPlayers().get(1).getVictoryPoints());
    }

    @Test
    public void testConflict(){
        SevenWonders sw = new SevenWonders();
        Player p1 = new Player("P1");
        p1.addShields(10);
        Player p2 = new Player("P2");
        p2.addShields(5);
        sw.conflict(p1,p2,5);
        // After the conflict, that P1 should have won, P1 gained 5 points and P2 lost 2
        assertEquals(5, p1.getVictoryPoints());
        assertEquals(-1, p2.getVictoryPoints());
        p2.addShields(5);
        // Now P1 and P2 should have equal number of shields
        sw.conflict(p1,p2,5);
        // Since there isn't any winner their VP shouldn't have changed
        assertEquals(5, p1.getVictoryPoints());
        assertEquals(-1, p2.getVictoryPoints());
    }

    @Test
    public void testSwitchHands() {
        SevenWonders game = new SevenWonders();

        // Add players to the game
        game.addPlayer("Alice");
        game.addPlayer("Bob");
        game.setAge(new Age(1,Initialization.createCardAge1(2),1));

        Hand hand1 = new Hand();
        Hand hand2 = new Hand();

        Card loom = new Card(CardEnum.LOOM, new Production(ResourceEnum.LOOM,1), null,false, null, null);
        Card glassworks = new Card(CardEnum.GLASSWORKS, new Production(ResourceEnum.GLASS,1), null,false, null, null);

        hand1.add(loom);
        hand2.add(glassworks);

        List<Player> players = game.getPlayers();

        players.get(0).setHand(hand1);
        players.get(1).setHand(hand2);

        game.switchHands();

        List<Card> handPlayer1 = players.get(0).getHand().getHand();
        List<Card> handPlayer2 = players.get(1).getHand().getHand();

        assertTrue(handPlayer2.contains(loom));

        assertTrue(handPlayer1.contains(glassworks));
    }



    @Test
    public void testAddPlayer() {
        SevenWonders game = new SevenWonders();

        game.addPlayer("Alice");


        // Verify that player1 has been added to the game
        assertEquals(1, game.getPlayers().size());
        assertEquals("Alice", game.getPlayers().get(0).getName());

        game.addPlayer("Bob");


        assertEquals(2, game.getPlayers().size());
        assertEquals("Bob", game.getPlayers().get(1).getName());
    }

    @Test
    public void testGetRightNeighbor(){
        SevenWonders sw = new SevenWonders();
        sw.addPlayer("P1");
        sw.addPlayer("P2");
        sw.addPlayer("P3");
        List <Player> players = sw.getPlayers();

        assertEquals(players.get(1), sw.getRightNeighbor(players.get(0)));
        assertEquals(players.get(2), sw.getRightNeighbor(players.get(1)));
        assertEquals(players.get(0), sw.getRightNeighbor(players.get(2)));
    }

    @Test
    public void testGetLeftNeighbor(){
        SevenWonders sw = new SevenWonders();
        sw.addPlayer("P1");
        sw.addPlayer("P2");
        sw.addPlayer("P3");
        List <Player> players = sw.getPlayers();

        assertEquals(players.get(2), sw.getLeftNeighbor(players.get(0)));
        assertEquals(players.get(0), sw.getLeftNeighbor(players.get(1)));
        assertEquals(players.get(1), sw.getLeftNeighbor(players.get(2)));
    }

    @Test
    public void testGetRightNeighborWithTwoPlayers(){
        SevenWonders sw = new SevenWonders();
        sw.addPlayer("P1");
        sw.addPlayer("P2");
        List <Player> players = sw.getPlayers();

        assertEquals(players.get(1), sw.getRightNeighbor(players.get(0)));
        assertEquals(players.get(0), sw.getRightNeighbor(players.get(1)));
    }

    @Test
    public void testGetLeftNeighborWithTwoPlayers(){
        SevenWonders sw = new SevenWonders();
        sw.addPlayer("P1");
        sw.addPlayer("P2");
        List <Player> players = sw.getPlayers();

        assertEquals(players.get(1), sw.getLeftNeighbor(players.get(0)));
        assertEquals(players.get(0), sw.getLeftNeighbor(players.get(1)));
    }

}
