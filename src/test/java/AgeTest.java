import game.Age;
import game.card.Card;
import game.card.CardEnum;
import game.resource.Production;
import game.resource.ResourceEnum;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
public class AgeTest {

    private Age age;
    private Card card1;
    private Card card2;
    private Card card3;
    @BeforeEach
    public void setUp() {
        card1 = new Card(CardEnum.LUMBER_YARD,  new Production(ResourceEnum.WOOD, 1), new ArrayList<>(),false, null, null);
        card2 = new Card(CardEnum.PRESS, new Production(ResourceEnum.CLAY, 1), new ArrayList<>(),false, null, null);
        card3 = new Card(CardEnum.PRESS, new Production(ResourceEnum.CLAY, 3), new ArrayList<>(),false, null, null);
        List<Card> cards = new ArrayList<>();
        cards.add(card1);
        cards.add(card2);
        cards.add(card3);
        age = new Age(1, cards, 1);
    }

    @Test
    public void testRemoveCard() {
        age.removeCard(card1);
        List<Card> expectedCards = new ArrayList<>();
        expectedCards.add(card2);
        expectedCards.add(card3);
        Assertions.assertEquals(expectedCards, age.getCards());
    }

    @Test
    public void testRemoveCardName() {
        age.removeCardName(CardEnum.PRESS);
        List<Card> expectedCards = new ArrayList<>();
        expectedCards.add(card1);
        Assertions.assertEquals(expectedCards, age.getCards());
    }

}
