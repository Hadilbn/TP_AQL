package tp1.BranchConvergeTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.tp1.QuadraticEquation;

public class Exo4Test {
    @Test
    void testBranches() {
        // Branche if (delta > 0)
        assertEquals(2, QuadraticEquation.solve(1, -5, 6).length);

        // Branche else if (delta == 0)
        assertEquals(1, QuadraticEquation.solve(1, 4, 4).length);

        // Branche else (delta < 0)
        assertNull(QuadraticEquation.solve(2, 1, 2));
    }
}