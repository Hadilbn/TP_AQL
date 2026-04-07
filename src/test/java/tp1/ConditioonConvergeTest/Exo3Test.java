package tp1.ConditioonConvergeTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.tp1.BinarySearch;

public class Exo3Test {
    @Test
    void testConditions() {
        int[] array = {5}; // Tableau de taille 1

        // Condition (low <= high) est VRAIE (0 <= 0)
        assertEquals(0, BinarySearch.binarySearch(array, 5));

        // Condition (low <= high) devient FAUSSE
        // (Par exemple en cherchant 10, low deviendra 1, high restera 0 -> 1 <= 0 est faux)
        assertEquals(-1, BinarySearch.binarySearch(array, 10));
    }
}