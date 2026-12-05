import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class FizzBuzzTest {

    @Test
    void testNumberOne() {
        assertEquals("1", FizzBuzz.convert(1));
    }

    @Test
void testFizz() {
    assertEquals("Fizz", FizzBuzz.convert(3));
}
    @Test
void testBuzz() {
    assertEquals("Buzz", FizzBuzz.convert(5));
}
    @Test
void testFizzBuzz() {
    assertEquals("FizzBuzz", FizzBuzz.convert(15));
}
    @Test
void testNormalNumber() {
    assertEquals("7", FizzBuzz.convert(7));
}

@Test
void testGenerateOneToHundred() {
    List<String> result = FizzBuzz.generate();

    assertEquals(100, result.size());
    assertEquals("1", result.get(0));
    assertEquals("Fizz", result.get(2));
    assertEquals("Buzz", result.get(4));
    assertEquals("FizzBuzz", result.get(14));
    assertEquals("Buzz", result.get(99));
}

}





