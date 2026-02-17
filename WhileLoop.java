//Write a Java program to print multiplication table of a given number using loop
import java.util.Scanner;
public class WhileLoop {
    public static void main(String[] args) {

        //While loop

        Scanner sc2 = new Scanner(System.in);

        System.out.println("Enter the number: ");

        int num2 = sc2.nextInt();

        int y=1;

        while( y<=12)
        {
            System.out.println(num2+"x"+y+"="+num2*y);
            y++;
        }
        sc2.close();
    }
}