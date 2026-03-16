import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MeasuresOfDispersionTest {

    @Test
    public void testCalculateMean() {
        int[] numbers = {4, 8, 6, 5, 3, 7};
        double expectedMean = (4 + 8 + 6 + 5 + 3 + 7) / 6.0;
        double actualMean = MeasuresOfDispersion.calculateMean(numbers);
        assertEquals(expectedMean, actualMean);
    }

   
}
