// Write a predicate funxtion that takes an array as an argument and return an array with true for even numbers and false for odd numbers



public class EvenAndOdd      { 


public static boolean [] findEvenOrOdd (int [] numbers)     {

   boolean [] arrayNumbers = new boolean [numbers.length];
    
    for (int count = 0; count < numbers.length; count++)    {
        if (numbers[count] % 2 == 0)        {
            arrayNumbers[count] = true;

                    }

        else        {
            arrayNumbers[count] = false;

                    }
            
                }
            return arrayNumbers;
            }


    public static void main (String[] args)     {
    
    int [] numbers = {5, 7, 6, 4, 2, 1, 6, 87, 42};
    
    boolean[] newArray = findEvenOrOdd(numbers);

    for (int count = 0; count < newArray.length; count++)      {
        System.out.println (newArray[count] + " ");

            }

        }



            
   
        }


        
