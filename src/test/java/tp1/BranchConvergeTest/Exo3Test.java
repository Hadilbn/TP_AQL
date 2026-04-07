package tp1.BranchConvergeTest;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.tp1.BinarySearch;

public class Exo3Test {
    @Test
    void testBranches() {
        int[] array = {1, 3, 5, 7, 9};

        // Branche 1 : element == array[mid] (Succès immédiat)
        assertEquals(2, BinarySearch.binarySearch(array, 5));

        // Branche 2 : element < array[mid] (Aller à gauche)
        assertEquals(0, BinarySearch.binarySearch(array, 1));

        // Branche 3 : element > array[mid] (Aller à droite)
        assertEquals(4, BinarySearch.binarySearch(array, 9));

        // Branche 4 : Sortie de boucle while (Élément non trouvé)
        assertEquals(-1, BinarySearch.binarySearch(array, 2));
    }
}
