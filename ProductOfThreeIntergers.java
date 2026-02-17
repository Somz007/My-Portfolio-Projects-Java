//Write a program that calculates and prints the product of three integers.

import java.util.Scanner;
public class ProductOfThreeIntergers 
{ 
    public static void main(String[] args)
    {    
        Scanner userInput = new Scanner(System.in); 

        System.out.print("Enter first integer: "); 
        int x = userInput.nextInt();

        System.out.print("Enter second integer: ");
        int y = userInput.nextInt();
      
        System.out.print("Enter third integer: ");
        int z = userInput.nextInt();

        int result = x * y * z;

        System.out.printf("Product is %d%n", result);

        userInput.close();
    } 
}