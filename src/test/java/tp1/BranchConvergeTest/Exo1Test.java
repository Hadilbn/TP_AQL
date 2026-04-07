package tp1.BranchConvergeTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.tp1.Palindrome;

public class Exo1Test {
    @Test
    void testBranches() {
        // Branche 1 : if (s == null) est VRAI
        assertThrows(NullPointerException.class, () -> Palindrome.isPalindrome(null));

        // Branche 2 : if (s == null) est FAUX (else implicite) + While est VRAI
        // Branche 3 : if (s.charAt(i) != s.charAt(j)) est VRAI
        assertFalse(Palindrome.isPalindrome("ab"));

        // Branche 4 : if (s.charAt(i) != s.charAt(j)) est FAUX (else implicite)
        // Branche 5 : while (i < j) est FAUX (fin de boucle)
        assertTrue(Palindrome.isPalindrome("a"));
    }
}