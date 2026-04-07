package tp1.ConditioonConvergeTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.tp1.Anagram;

public class Exo2Test {
    @Test
    void testConditions() {
        // Condition 1 : s1 est null (VRAI || FAUX) -> VRAI
        assertThrows(NullPointerException.class, () -> Anagram.isAnagram(null, "a"));

        // Condition 2 : s2 est null (FAUX || VRAI) -> VRAI
        assertThrows(NullPointerException.class, () -> Anagram.isAnagram("a", null));

        // Condition 3 : Les deux sont non-null (FAUX || FAUX) -> FAUX (continue le code)
        // Condition 4 : Longueurs différentes
        assertFalse(Anagram.isAnagram("a", "bb"));

        // Condition 5 : Longueurs égales
        assertTrue(Anagram.isAnagram("a", "a"));
    }
}