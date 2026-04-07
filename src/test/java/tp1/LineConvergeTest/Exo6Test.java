package tp1.LineConvergeTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.tp1.FizzBuzz;

public class Exo6Test {
    @Test
    void testLines() {
        // Couvre la ligne return "FizzBuzz"
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzz(15));

        // Couvre la ligne return "Fizz"
        assertEquals("Fizz", FizzBuzz.fizzBuzz(3));

        // Couvre la ligne return "Buzz"
        assertEquals("Buzz", FizzBuzz.fizzBuzz(5));

        // Couvre la ligne return String.valueOf(n)
        assertEquals("7", FizzBuzz.fizzBuzz(7));
    }
}
