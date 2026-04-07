package tp1.LineConvergeTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.tp1.QuadraticEquation;

public class Exo4Test {
    @Test
    void testLines() {
        // Delta > 0 : Exécute les lignes de calcul des deux racines
        // x² - 3x + 2 = 0 -> Delta = 1, racines = {2.0, 1.0}
        double[] result1 = QuadraticEquation.solve(1, -3, 2);
        assertNotNull(result1);
        assertEquals(2, result1.length);

        // Delta = 0 : Exécute la ligne de calcul de la racine unique
        // x² - 2x + 1 = 0 -> Delta = 0, racine = {1.0}
        double[] result2 = QuadraticEquation.solve(1, -2, 1);
        assertNotNull(result2);
        assertEquals(1, result2.length);

        // Delta < 0 : Exécute la ligne retournant null
        // x² + 1 = 0 -> Delta = -4
        assertNull(QuadraticEquation.solve(1, 0, 1));
    }
}
