//1. Write Text‐Based Application using Object‐Oriented Approach to display your name.
//Make use of a class containing a method to display your name and another class containing the main method

public class Name 
{ 
    public void display() 
    { 
        System.out.println("Semeshan");
    } 
}
    class DisplayName 
    { 
        public static void main(String[] args) 
        {
         Name myname = new Name();
         myname.display();
        } 
    }