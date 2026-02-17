//Write a Java program to print multiplication table of a given number using loop
import java.util.Scanner;
public class DoWhileLoop {
    public static void main(String[] args) {

        //Do..While loop

        Scanner sc3 = new Scanner(System.in);

        System.out.println("Enter the number: ");

        int num3 = sc3.nextInt();

        int z=1;

        do
        {
            System.out.println(num3+"x"+z+"="+num3*z);
            z++;
        }
        while( z<=12);
        sc3.close();
    }
}