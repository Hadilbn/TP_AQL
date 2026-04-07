package tp1.BranchConvergeTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.tp1.RomanNumeral;

public class Exo5Test {
    @Test
    void testBranches() {
        // Branche : n < 1
        assertThrows(IllegalArgumentException.class, () -> RomanNumeral.toRoman(-5));

        // Branche : n > 3999
        assertThrows(IllegalArgumentException.class, () -> RomanNumeral.toRoman(5000));

        // Branche : n est dans l'intervalle valide (boucle while exécutée)
        // On choisit 4 pour tester les symboles combinés (IV)
        assertEquals("IV", RomanNumeral.toRoman(4));

        // On choisit 1987 pour tester plusieurs passages dans les boucles
        assertEquals("MCMLXXXVII", RomanNumeral.toRoman(1987));
    }
}
