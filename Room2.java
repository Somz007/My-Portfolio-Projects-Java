//Convert the Room class to an interactive application. 
//Instead of assigning values to the length and width variables, accept them from the user as input. 
//As output, echo the user’s entries as well as displaying the floor space. 
//Save the revised class as Room2.java.

import java.util.Scanner;
public class Room2 {
    public static void main(String[] args) {
        Scanner userInput1 = new Scanner(System.in);
        System.out.println("Enter lenght: ");
        int lenght = userInput1.nextInt();

        Scanner userInput2 =  new Scanner(System.in);
        System.out.println("Enter width: ");
        int width = userInput2.nextInt();

        int area = lenght * width;
        System.out.println("The floor space is " + area + " square feet");

        userInput1.close();
        userInput2.close();
    }
}