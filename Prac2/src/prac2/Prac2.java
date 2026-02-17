/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prac2;
import java.util.Scanner;
/**
 *
 * @author Semeshan
 */
public class Prac2 {

    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
        char operator;
        Double number1, number2, result;

        // create an object of Scanner class
        Scanner userInput = new Scanner(System.in);

        // ask users to enter operator
        System.out.println("Choose an operator: +, -, *, or /");
        operator = userInput.next().charAt(0);

        // ask users to enter numbers
        System.out.println("Enter first number");
        number1 = userInput.nextDouble();

        System.out.println("Enter second number");
        number2 = userInput.nextDouble();

        switch (operator) {

             // performs addition between numbers
            case '+':
                result = number1 + number2;
                System.out.println(number1 + " + " + number2 + " = " + result);
            break;

            // performs subtraction between numbers
            case '-':
                result = number1 - number2;
                System.out.println(number1 + " - " + number2 + " = " + result);
            break;

            // performs multiplication between numbers
            case '*':
                result = number1 * number2;
                System.out.println(number1 + " * " + number2 + " = " + result);
            break;

            // performs division between numbers
            case '/':
                result = number1 / number2;
                System.out.println(number1 + " / " + number2 + " = " + result);
            break;

            default:
                System.out.println("Invalid operator!");
            break;
        }
        userInput.close();
    }
}
