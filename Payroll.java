//Write a class that declares a user’s hourly rate of pay and the number of hours worked. 
//Display the user’s gross pay, the withholding tax (15% of gross pay), and the net pay (gross pay – withholding). 
//Save the class as Payroll.java. 

public class Payroll {
    public static void main(String[] args)
	{
		int hours = 6;
		int rate = 100;
		double tax = 0.15;
		double grosspay = (hours * rate);
		double withholdingtax = (grosspay * tax);
		double netpay = (grosspay - withholdingtax);

		System.out.println("You worked " + hours + " hours at R " + rate + " per hour");

        System.out.println("Gross pay: R " + grosspay);

        System.out.println("Withholding tax: R " + withholdingtax);

        System.out.println("Net pay: R" + netpay);
	}
}