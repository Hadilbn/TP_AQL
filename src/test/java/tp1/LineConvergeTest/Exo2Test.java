package tp1.LineConvergeTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.tp1.Anagram;

public class Exo2Test {
    @Test
    void testLines() {
        // Couvre le cas null (Lignes 188-190)
        assertThrows(NullPointerException.class, () -> Anagram.isAnagram(null, "abc"));

        // Couvre le cas de longueurs différentes (Lignes 192-194)
        assertFalse(Anagram.isAnagram("abc", "abcd"));

        // Couvre le traitement des maps et le succès (Lignes 195-207)
        assertTrue(Anagram.isAnagram("listen", "silent"));
    }
}