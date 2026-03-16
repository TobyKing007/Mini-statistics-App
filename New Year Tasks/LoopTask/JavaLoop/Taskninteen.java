public class Taskninteen {
    public static void main(String[] args) {

        int number = 54789;
        int largest = 0;

        while (number != 0) {
            int digit = number % 10; 
            if (digit > largest )        {
                largest = digit;
            
            }

             number = number / 10; 
        }

        System.out.println(largest);
    }
}
