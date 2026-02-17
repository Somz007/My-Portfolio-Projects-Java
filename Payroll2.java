//Convert the Payroll class to an interactive application.
//Instead of assigning values, accept them from the user as input.
//Display the user’s gross pay, the withholding tax (15% of gross pay), and the net pay (gross pay – withholding). 
//Save the class as Payroll2.java. 

import java.util.Scanner;
public class Payroll2 {
    public static void main(String[] args)
	{
		Scanner userInput = new Scanner(System.in);

		System.out.print("Enter hourly pay rate: ");
		int rate = userInput.nextInt();


		System.out.print("Enter hours worked: ");
		int hours = userInput.nextInt();

		System.out.println("You worked " + hours + " hours at R " + rate);

		double grosspay = (hours * rate);
        System.out.println("Gross pay: R " + grosspay);

		double tax = 0.15;
		double withholdingtax = (grosspay * tax);
        System.out.println("Withholding tax: R " + withholdingtax);

		double netpay = (grosspay - withholdingtax);
        System.out.println("Net pay: R" + netpay);
        
        userInput.close();
	}
}