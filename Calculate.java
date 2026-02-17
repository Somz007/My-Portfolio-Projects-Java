import java.util.Random;
import java.util.Scanner;
public class Calculate {
    //define a counter
    static int counter = 0;
    public static void main(String[] args) {
        // define a sentinal Odd value
        boolean odd = true;
        // define random function variable
        Random random = new Random();
        // define a scanner function variable
        Scanner input = new Scanner(System.in);
        while (odd){ // INSERT SENTINAL DEFINED VALUE 
            // insert random value
            int value1 = random.nextInt(10)+1;
            // insert random value
            int value2 = random.nextInt(10)+1;
            // prototype a result value;
            int value3 = 0;
            // ask user for operation
            System.out.println("Choose an operation: (+, -, x, *, /)");
            // get the user input to a string
            String operation = input.nextLine();
            // convert users string to a char
            char op = operation.charAt(0);
            switch (op) {
                case '+':
                    // Add operation
                    value3 = value1 + value2;
                    break;
                case '-':
                    // Add operation
                    value3 = value1 - value2;
                    break;
                case 'x':
                    // Add operation
                    value3 = value1 * value2;
                    break;
                case '*':
                    // Add operation
                    value3 = value1 * value2;
                    break;
                case '/':
                    // Add operation
                    value3 = value1 / value2;
                    break;
                default:
                    break;
            }
            if (value3 % 2 == 0) { // check if result is even.
                // increment counter
                counter += 2;
                // print result + stuff
                System.out.println("Your number is " + value3 + " even");
            } else {
                // increment counter
                counter += 2;
                // print result + stuff
                System.out.println("Your number is " + value3 + " odd");
                // change sentinal value so that while loop breaks
                odd = false;
                break;
            }
        }
        // close the scanner function HINT: scannername.close()
        input.close();
    }
}