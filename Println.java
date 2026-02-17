//Write an application that displays the numbers 1 to 4 on the same line, with each pair of adjacent numbers separated by one space. 
//Write the application using the following techniques:
    //a. Use one System.out.println statement.
    //b. Use four System.out.print statements.
    //c. Use one System. out. printf statement
public class Println {
    public static void main(String[] args) 
    { 
        int num1 = 1; 

        int num2 = 2; 

        int num3 = 3; 
        
        int num4 = 4; 

        System.out.println(num1 + " " + num2 + " " + num3 + " " + num4); 

        System.out.print(num1 + " " + num2 + " " + num3 + " " + num4); 

        System.out.printf("\n%d %d %d %d",num1,num2,num3,num4); 
    } 
}