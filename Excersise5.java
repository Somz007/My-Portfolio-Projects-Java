//Write an application that asks the user to enter two integers, obtains them from the user and displays the larger number 
//followed by the words “is larger”. If the numbers are equal, print “These numbers are equal”
import java.util.Scanner;
public class Excersise5 {
    public static void main(String[] args) 
	{
		Scanner userInput = new Scanner(System.in);
		
		System.out.print("Enter first integer: ");
		int num1 = userInput.nextInt();
		
		System.out.print("Enter second integer: ");
		int num2 = userInput.nextInt();
		
		if (num1 > num2)
			System.out.printf("%d is larger than %d\n",num1,num2);
		
		if (num1 < num2)
			System.out.printf("%d is larger than %d\n", num2, num1);
		
		if (num1 == num2)
			System.out.println("These numbers are equal");

        userInput.close();
	}
}