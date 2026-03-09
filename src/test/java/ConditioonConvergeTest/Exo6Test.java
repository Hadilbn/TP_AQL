package ConditioonConvergeTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.FizzBuzz;

public class Exo6Test {
    @Test
    void testConditions() {
        // Condition n % 15 == 0
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzz(45));

        // Condition n % 3 == 0
        assertEquals("Fizz", FizzBuzz.fizzBuzz(6));

        // Condition n % 5 == 0
        assertEquals("Buzz", FizzBuzz.fizzBuzz(20));

        // Condition aucune divisibilité
        assertEquals("2", FizzBuzz.fizzBuzz(2));
    }
}