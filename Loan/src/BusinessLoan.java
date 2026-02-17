/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Semeshan
 */
public class BusinessLoan extends Loan{
    
    public BusinessLoan(String loanNum, String lastName, double loanAmt, int term, double primeIntRate) {
        super(loanNum, lastName, loanAmt, term);
        super.rate = (101 / 100) * primeIntRate;
    }
}
