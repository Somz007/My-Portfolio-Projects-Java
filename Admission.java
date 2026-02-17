//Write an application for a college’s admissions office. 
//Prompt the user for a student’s numeric high school grade point average (for example, 3.2) 
//and an admission test score from 0 to 100. Display the message “Accept” if the student has any of the following:
    //A grade point average of 3.0 or above and an admission test score of at least 60
    //A grade point average below 3.0 and an admission test score of at least 80
    //If the student does not meet either of the qualification criteria, display “Reject”. Save the file as Admission.java. 

import java.util.Scanner;
public class Admission {

    public static void main(String[] args)
    {
        Scanner userInput = new Scanner(System.in);
  
        System.out.println("Please enter your Grade Point Average: ");
  
        double gpa = userInput.nextDouble();
  
        System.out.println("Please enter your test score: ");
  
        double score = userInput.nextDouble();
  
        if(gpa >= 3.0)
            {
                if(score >= 60)
                System.out.println("Accept");
   
                else if(score >= 80)
                System.out.println("Accept");
            }
        else 
        System.out.println("Reject");
        
        userInput.close();
    }
}