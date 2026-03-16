public class TaskTwenty {
    public static void main(String[] args) {

        int number = 54789;
        int smallest = 9;

        while (number != 0) {
            int digit = number % 10; 
            if (digit < smallest )        {
                smallest = digit;
            
            }

             number = number / 10; 
        }

        System.out.println(smallest);
    }
}
