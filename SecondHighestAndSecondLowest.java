public class SecondHighestAndSecondLowest     {

    public static double findLargest (double [] numbers)       {
    
    double largest = numbers[0];

    for (int element = 0; element < numbers.length; element++)     {
        if (numbers[element] > largest)
            largest = numbers[element];
            
            }

        return largest;
   
   
        }


    public static double findSecondLargest (double [] numbers)       {
    
    double largest = numbers[0];
    double secondLargest = numbers[1];

    for (int element = 0; element < numbers.length; element++)     {
        if (numbers[element] > largest) {
            secondLargest = largest;
            largest = numbers[element];
            }
        else if (numbers[element] > largest && numbers[element] != largest)     {
                secondLargest = numbers[element];

                }
        }

        return secondLargest;
        

        }




    public static double findLowest (double [] numbers)       {
    
    double lowest = numbers[0];

    for (int element = 0; element < numbers.length; element++)     {
        if (numbers[element] < lowest)
            lowest = numbers[element];
            
            }

        return lowest;
   
   
        }



    public static double findSecondLowest (double [] numbers)       {
    
    double lowest = numbers[0];
    double secondLowest = numbers[1];

    for (int element = 0; element < numbers.length; element++)     {
        if (numbers[element] < lowest)      {
            secondLowest = lowest;
            lowest = numbers[element];
            }
        else if (numbers[element] < lowest && numbers[element] != lowest)     {
                secondLowest = numbers[element];

                }

            }

        return secondLowest;
        

        }

    public static double findRange  (double [] numbers)     {
    
    double secondLargest = findSecondLargest(numbers);
    double secondLowest =findSecondLowest(numbers);
    
    double range = secondLargest - secondLowest;

    return range;
            }    


    }













