import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {
    public static String convert(int n) {
        if (n % 3 == 0 && n % 5 == 0) {
            return "FizzBuzz";
        }

        if (n % 3 == 0) {
            return "Fizz";
        }

        if (n % 5 == 0) {
            return "Buzz";
        }

        return String.valueOf(n);
    }

    public static List<String> generate() {
        List<String> result = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            result.add(convert(i));
        }

        return result;
    }

    public static void main(String[] args){
        for (int i = 1; i <= 100; i++) {
            System.out.println(convert(i));
        }
    }
}