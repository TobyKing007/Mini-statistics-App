// write a functio  that takes in an aray of numbers and return an array of double of the length of the input array with double the value

public class DoubleArray        {

    public static int [] doubleTheArray (int [] numbers)    {

    int [] bigArray = new int [numbers.length * 2];

    for (int count = 0; count < numbers.length; count++)        {
        bigArray[count] = numbers[count];

            }

    for (int count = 0; count < bigArray.length; count++)      {
        bigArray[count + numbers.length] = numbers[count] * 2;


                }
        return bigArray;

            }
        }
