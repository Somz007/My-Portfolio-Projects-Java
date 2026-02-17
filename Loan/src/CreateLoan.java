/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Semeshan
 */
public class CreateLoan {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int x = 0;
        double primeIntRate;
        String type;
        Scanner input = new Scanner(System.in);
        Loan loanDetails[] = new Loan[5];
        System.out.println("Please enter the prime interest rate");
        primeIntRate = input.nextDouble();
        input.nextLine();
        System.out.println("Please enter a loan type. Choose either Business or Personal. If you don't type it like that you'll get an error.");
        type = input.nextLine();

        for(x = 0; x < 6; ++x) {
            if (type.equalsIgnoreCase("Business")) {
                System.out.println("What is the account number on the loan?");
                String loanNum = input.nextLine();
                System.out.println("What is the last name on the account?");
                String lastName = input.nextLine();
                System.out.println("What is the loan amount? If you put more then 100k it'll only accept up to 100k");
                double loanAmt = input.nextInt();
                System.out.println("What is the term on the account? If you enter something other then 1, 3, or 5 it will default to a short term.");
                int term = input.nextInt();
                loanDetails[x] = new BusinessLoan(loanNum, lastName, loanAmt, term, primeIntRate);
                System.out.println("The Company's Name is " + Loan.COMPANY);
                System.out.println(loanDetails[x].toString());
                System.exit(0);
            }
            else if (type.equalsIgnoreCase("Personal")) {
                System.out.println("What is the account number on the loan?");
                String loanNum = input.nextLine();
                System.out.println("What is the last name on the account?");
                String lastName = input.nextLine();
                System.out.println("What is the loan amount? If you put more then 100k it'll only accept up to 100k");
                double loanAmt = input.nextInt();
                System.out.println("What is the term on the account? If you enter something other then 1, 3, or 5 it will default to a short term.");
                int term = input.nextInt();
                loanDetails[x] = new PersonalLoan(loanNum, lastName, loanAmt, term, primeIntRate);
                System.out.println("The Company's Name is " + Loan.COMPANY);
                System.out.println(loanDetails[x].toString());
                System.exit(0);
            } else {
                System.out.println("You've entered an invalid type. Please restart and try again.");
                System.exit(0);
            }
        }
    }
}