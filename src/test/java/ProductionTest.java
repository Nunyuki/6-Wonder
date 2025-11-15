import game.resource.Production;
import game.resource.ResourceEnum;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
public class ProductionTest {

    @Test
    public void testIncreaseQuantity() {
        Production production = new Production(ResourceEnum.ORE, 1);
        production.increaseQuantity(2);
        Assertions.assertEquals(3, production.getQuantity());
    }
}
