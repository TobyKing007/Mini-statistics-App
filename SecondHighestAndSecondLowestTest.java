import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SecondHighestAndSecondLowestTest {

    @Test
    public void testThatLowestNumberIsWorking() {

        double[] numbers = {2, 5, 7, 1, 6, 9};

        SecondHighestAndSecondLowest testMethod = new SecondHighestAndSecondLowest();

        double expectedLowestNumber = 1;

        double actualLowestNumber = testMethod.findLowest(numbers);

        assertEquals(expectedLowestNumber, actualLowestNumber);

    }

    @Test
    public void testThatHighestNumberIsWorking() {

        double[] numbers = {2, 5, 7, 1, 6, 9};

        SecondHighestAndSecondLowest testMethod = new SecondHighestAndSecondLowest();

        double expectedHighestNumber = 9;

        double actualHighestNumber = testMethod.findLargest(numbers);

        assertEquals(expectedHighestNumber, actualHighestNumber);


        

        }

 @Test
    public void testThatSecondHighestNumberIsWorking() {

        double[] numbers = {2, 5, 7, 1, 6, 9};

        SecondHighestAndSecondLowest testMethod = new SecondHighestAndSecondLowest();

        double expectedSecondHighestNumber = 7;

        double actualSecondHighestNumber = testMethod.findSecondLargest(numbers);

        assertEquals(expectedSecondHighestNumber, actualSecondHighestNumber);


        

        }
@Test
    public void testThatSecondLowestNumberIsWorking() {

        double[] numbers = {2, 5, 7, 1, 6, 9};

        SecondHighestAndSecondLowest testMethod = new SecondHighestAndSecondLowest();

        double expectedSecondLowestNumber = 2;

        double actualSecondLowestNumber = testMethod.findSecondLowest(numbers);

        assertEquals(expectedSecondLowestNumber, actualSecondLowestNumber);


        

        }



@Test
    public void testForRange() {

        double[] numbers = {2, 5, 7, 1, 6, 9};

        SecondHighestAndSecondLowest testMethod = new SecondHighestAndSecondLowest();

        double expectedRange = 5;

        double actualRange = testMethod.findRange(numbers);

        assertEquals(expectedRange, actualRange);


        

        }



}






