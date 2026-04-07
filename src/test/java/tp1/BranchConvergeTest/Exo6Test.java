package tp1.BranchConvergeTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.tp1.FizzBuzz;

public class Exo6Test {
    @Test
    void testBranches() {
        // Branche : n % 15 == 0 (VRAI)
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzz(30));

        // Branche : n % 15 != 0 (FAUX) -> n % 3 == 0 (VRAI)
        assertEquals("Fizz", FizzBuzz.fizzBuzz(9));

        // Branche : n % 3 != 0 (FAUX) -> n % 5 == 0 (VRAI)
        assertEquals("Buzz", FizzBuzz.fizzBuzz(10));

        // Branche : Toutes les conditions sont FAUSSES
        assertEquals("11", FizzBuzz.fizzBuzz(11));
    }
}