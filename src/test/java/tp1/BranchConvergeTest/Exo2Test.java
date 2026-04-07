package tp1.BranchConvergeTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.tp1.Anagram;

public class Exo2Test {
    @Test
    void testBranches() {
        // Branche : s1 ou s2 est null
        assertThrows(NullPointerException.class, () -> Anagram.isAnagram(null, "a"));
        assertThrows(NullPointerException.class, () -> Anagram.isAnagram("a", null));

        // Branche : s1.length() != s2.length()
        assertFalse(Anagram.isAnagram("abc", "ab"));

        // Branche : s1.length() == s2.length() ET sont anagrammes
        assertTrue(Anagram.isAnagram("rail", "liar"));

        // Branche : s1.length() == s2.length() ET ne sont PAS anagrammes
        // (Ceci teste la branche où map1.equals(map2) est FAUX)
        assertFalse(Anagram.isAnagram("abc", "abd"));
    }
}