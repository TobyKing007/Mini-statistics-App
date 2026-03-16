import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DoubleArrayTest    {

    @Test
    public void testForLengthOfNewArray()      {
    int[] numbers = {23, 42, 97,};
    int [] actual = DoubleArray.doubleTheArray(numbers);
    assertEquals (numbers.length * 2, actual.length);
             }

        }
