import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class EvenAndOddTest     {

    @Test
    public void testForEvenAndOddNumbers()   {

    int[] numbers = {23, 42, 97, 31, 37, 12};
    boolean[] expected = {false, true, false, false, false, true};
    boolean[] actual = EvenAndOdd.findEvenAndOdd(numbers);
    assertArrayEquals (expected, actual);

        }

    }
