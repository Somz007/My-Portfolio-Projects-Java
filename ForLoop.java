//Write a Java program to print multiplication table of a given number using loop
import java.util.Scanner;
public class ForLoop {
    public static void main(String[] args) {

        //For loop

        Scanner sc1 = new Scanner(System.in);

        System.out.println("Enter the number: ");

        int num1 = sc1.nextInt();

        for(int x=1; x<=12; x++)
        {
            System.out.println(num1+"x"+x+"="+num1*x);
        }
        sc1.close();
    }
}
