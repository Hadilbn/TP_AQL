package tp1.LineConvergeTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.tp1.Exo2Correction;

/**
 * Test de couverture des lignes pour la version corrigée de l'exercice 2.
 */
public class Exo2Test2 {

    @Test
    void testLinesExo2() {
        // 1. Couvre la ligne du jet d'exception (if s1 == null || s2 == null)
        assertThrows(NullPointerException.class, () -> {
            Exo2Correction.isAnagram(null, "abc");
        });

        // 2. Couvre la ligne du retour faux pour longueurs différentes (if s1.length != s2.length)
        assertFalse(Exo2Correction.isAnagram("abc", "abcd"));

        // 3. Couvre l'initialisation des Maps, la boucle for entière (grâce à la correction <)
        // et le retour final (map1.equals(map2))
        assertTrue(Exo2Correction.isAnagram("listen", "silent"));

        // 4. Couvre le cas où les longueurs sont égales mais les caractères diffèrent
        // (pour s'assurer que map1.equals(map2) retourne false)
        assertFalse(Exo2Correction.isAnagram("abc", "abd"));
    }
}
