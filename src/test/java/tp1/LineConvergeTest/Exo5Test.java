package tp1.LineConvergeTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.tp1.RomanNumeral;

public class Exo5Test {
    @Test
    void testLines() {
        // Test de l'exception (Lignes de validation 1-3999)
        assertThrows(IllegalArgumentException.class, () -> RomanNumeral.toRoman(0));
        assertThrows(IllegalArgumentException.class, () -> RomanNumeral.toRoman(4000));

        // Test de la boucle de conversion (Lignes de construction du String)
        // Le nombre 10 couvre la recherche dans le tableau et l'ajout au StringBuilder
        assertEquals("X", RomanNumeral.toRoman(10));
    }
}
