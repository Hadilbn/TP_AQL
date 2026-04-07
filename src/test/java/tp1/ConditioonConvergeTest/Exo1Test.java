package tp1.ConditioonConvergeTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.tp1.Palindrome;

public class Exo1Test {
    @Test
    void testConditions() {
        // Condition (s == null) : VRAI
        assertThrows(NullPointerException.class, () -> Palindrome.isPalindrome(null));

        // Condition (s == null) : FAUX
        // Condition (i < j) : VRAI (pour "aba", 0 < 2 est vrai)
        // Condition (s.charAt(i) != s.charAt(j)) : FAUX ('a' != 'a' est faux)
        assertTrue(Palindrome.isPalindrome("aba"));

        // Condition (i < j) : FAUX (fin de chaîne)
        assertTrue(Palindrome.isPalindrome(""));
    }
}