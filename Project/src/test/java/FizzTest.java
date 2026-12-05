import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FizzTest {

    @Test
    void testMultipleOfThree() {
        assertTrue(Fizz.isFizz(3));
        assertTrue(Fizz.isFizz(6));
        assertTrue(Fizz.isFizz(9));
        assertTrue(Fizz.isFizz(15));
        assertTrue(Fizz.isFizz(99));
    }

    @Test
    void testNotMultipleOfThree() {
        assertFalse(Fizz.isFizz(1));
        assertFalse(Fizz.isFizz(2));
        assertFalse(Fizz.isFizz(5));
        assertFalse(Fizz.isFizz(100));
    }
}