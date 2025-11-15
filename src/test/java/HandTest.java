import game.card.Card;
import game.card.CardEnum;
import game.card.Hand;
import game.resource.Production;
import game.resource.ResourceEnum;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

public class HandTest {
    private Hand hand;
    private Card card1;
    private Card card2;
    private Card card3;

    @BeforeEach
    public void setUp() {
        hand = new Hand();
        card1 = new Card(CardEnum.LUMBER_YARD, new Production(ResourceEnum.WOOD, 1), new ArrayList<>(),false, null, null);
        card2 = new Card(CardEnum.ORE_VEIN, new Production(ResourceEnum.ORE, 1), new ArrayList<>(),false, null, null);
        card3 = new Card(CardEnum.STONE_PIT, new Production(ResourceEnum.STONE, 1), new ArrayList<>(),false, null, null);
    }

    @Test
    public void testAdd() {
        hand.add(card1);
        Assertions.assertEquals(1, hand.size());
    }

    @Test
    public void testRemove() {
        hand.add(card1);
        hand.add(card2);
        hand.remove(0);
        Assertions.assertEquals(card2, hand.get(0));
    }

    @Test
    public void testRemoveCardFromName() {
        hand.add(card1);
        hand.add(card2);
        hand.add(card3);
        hand.removeCardFromName(CardEnum.LUMBER_YARD);
        Assertions.assertEquals(2, hand.size());
        Assertions.assertFalse(hand.isInHand(card1));
        Assertions.assertTrue(hand.isInHand(card2));
        Assertions.assertTrue(hand.isInHand(card3));
    }
}
