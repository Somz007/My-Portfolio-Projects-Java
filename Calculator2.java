//Write an application that asks the user to enter two integers, obtains them from the user and prints their sum,product, 
//difference and quotient (division).

import java.util.Scanner;
public class Calculator2 {
    public static void main(String[] args) 
    { 
        Scanner input=new Scanner(System.in);
		
		System.out.print("Enter first integer: ");
		int num1 = input.nextInt();
		
		System.out.print("Enter second integer: ");
		int num2 = input.nextInt();
		
		int sum	= num1 + num2;
		int product	= num1 * num2;
		int difference = num1 - num2;
		int quotient = num1 / num2;
		
		System.out.printf("Sum is %d\n", +sum);	
		System.out.printf("Product is %d\n", +product);
		System.out.printf("Difference is %d\n", +difference);
		System.out.printf("Quotient is %d\n", +quotient);
		
        input.close();
	}
}