//Write a Java Program to Accept the Marks of a Student and find Total Marks and Percentage
    //- Make use of an Array
    //- Make use of a loop
import java.util.Scanner;
public class AverageMark {   
    public static void main(String args[]) 
    {   
        Scanner userInput = new Scanner(System.in);

        System.out.println("Enter the total subjects ");
        int n = userInput.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter the marks secured in each subject ");

        for(int i=0;i<n;i++)
        {
            arr[i] = userInput.nextInt();
        }
        
        int total=0;

        for(int i=0;i<n;i++)
        {
            total=total+arr[i];
        }

        System.out.println("The total marks obtained is "+total);

        float percentage; 
        percentage = (total / (float)n); 

        System.out.println( "Total Percentage : " + percentage + "%");
        
        userInput.close();
    }   

}
