package tp1.ConditioonConvergeTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.tp1.RomanNumeral;

public class Exo5Test {
    @Test
    void testConditions() {
        // Condition (n < 1) est VRAIE
        assertThrows(IllegalArgumentException.class, () -> RomanNumeral.toRoman(0));

        // Condition (n > 3999) est VRAIE
        assertThrows(IllegalArgumentException.class, () -> RomanNumeral.toRoman(4000));

        // Les deux conditions sont FAUSSES (Nombre valide)
        // Condition de la boucle while (n >= values[i]) est VRAIE puis FAUSSE
        assertEquals("I", RomanNumeral.toRoman(1));
    }
}