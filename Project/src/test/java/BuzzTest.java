import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BuzzTest {

    @Test
    void testMultipleOfFive() {
        int[] numbers = {5, 10, 15, 20, 25, 50, 100};
        for (int n : numbers) {
            assertTrue(Buzz.isBuzz(n), "isBuzz(" + n + ")");
        }
    }

    @Test
    void testNotMultipleOfFive() {
        int[] numbers = {1, 2, 3, 6, 9, 99};
        for (int n : numbers) {
            assertFalse(Buzz.isBuzz(n), "isBuzz(" + n + ")");
        }
    }
}
