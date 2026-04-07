package tp1.ConditioonConvergeTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.tp1.QuadraticEquation;

public class Exo4Test {
    @Test
    void testConditions() {
        // Condition (delta > 0) évaluée à VRAI
        assertTrue(QuadraticEquation.solve(1, -10, 21).length == 2);

        // Condition (delta > 0) évaluée à FAUX
        // ET Condition (delta == 0) évaluée à VRAI
        assertTrue(QuadraticEquation.solve(1, 6, 9).length == 1);

        // Condition (delta > 0) évaluée à FAUX
        // ET Condition (delta == 0) évaluée à FAUX
        assertNull(QuadraticEquation.solve(1, 1, 1));
    }
}
