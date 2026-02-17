/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Semeshan
 */
abstract class Loan implements LoanConstant{
    protected String loanNum;
    protected String lastName;
    protected double loanAmt;
    protected double rate;
    protected int term;

    public Loan(String loanNum, String lastName, double loanAmt, int term) {
        this.loanNum = loanNum;
        this.lastName = lastName;
            
        if(loanAmt > MAXLOAN) {
            System.out.println("The Loan Amount is greater than the Max Value");
        } else {
            this.loanAmt = loanAmt;
        }
        switch(term) {
            case SHORT_TERM:
                this.term = term;
                break;
            case MEDIUM_TERM:
                this.term = term;
                break;
            case LONG_TERM:
                this.term = term;
                break;
            default:
                term = 1;
        }
    }
    public String toString() {
        double totalAmt = loanAmt + ((loanAmt * rate * term) / 100);
        return "Loan Number : " + loanNum + "\nLast Name : " + lastName + "\nLoan Amount : " + loanAmt + "\nInterest Rate : "+ rate 
                + "\nTerm in Years : " + term + "\nTotal Amount : "+ totalAmt + "\n";
    }
}