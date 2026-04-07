package tp1.LineConvergeTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.tp1.BinarySearch;

public class Exo3Test {
    @Test
    void testLines() {
        int[] array = {1, 3, 5, 7, 9};

        // Ligne 213-215 : Test du cas null (Exception)
        assertThrows(NullPointerException.class, () -> BinarySearch.binarySearch(null, 5));

        // Lignes 217-224 : Élément présent (Trouvé)
        assertEquals(2, BinarySearch.binarySearch(array, 5));

        // Ligne 227 : Élément absent (Retour -1)
        assertEquals(-1, BinarySearch.binarySearch(array, 10));
    }
}
