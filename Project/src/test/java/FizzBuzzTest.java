import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class FizzBuzzTest {
    // Buzz – ปิยพันธ์
    @Test
        void multipleOf5ReturnsBuzz() {
        int[] numbers = {5, 10, 20, 25, 35, 50, 100};
        for (int n : numbers) {
            assertEquals("Buzz", FizzBuzz.convert(n), "convert(" + n + ")");
        }

    }   
}
