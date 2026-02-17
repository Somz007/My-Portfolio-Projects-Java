/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sales;

//Sales.java
import java.util.Scanner;
public class Sales
{
    public void SalesSummary(int artPosition){

    }
    interface One{
        
    }
    abstract class Total{
        
    }
   void show()
    {
        
    }
}
  
// Inherited class
class Art extends Sales {
    // This method overrides show() of artsearchoop
    @Override
    void show()
    {
        
         
 Scanner console=new Scanner(System.in);
 // declared variables
  int rowSum=0;
  int colSum=0;
  int colSum1=0;
  int colSum2=0;
  
  //String array stored 5 artists names
  String artistNames[]=
   {"Master KG",
   "DJ B Coffee",
   "Bruno Mars",
   "Foo Fighters",
   "T Swift"};

  /*create a sample 5x3 column array to store sales 
   * of cd, dvd and blue ray items*/
  int artistSales[][]=
   {
     {900_000,800_000,500_000},
     {700_000,500_000,500_000},
     {800_000,100_000,50_000},
     {100_000,200_000,200_000},
     {300_000,100_000,50_000}
   };

    // If we change public to anything else,
    // we get compiler error
    colSum=artistSales[0][0]+artistSales[1][0]+artistSales[2][0]+artistSales[3][0]+artistSales[4][0];
    colSum1=artistSales[0][1]+artistSales[1][1]+artistSales[2][1]+artistSales[3][1]+artistSales[4][1];
    colSum2=artistSales[0][2]+artistSales[1][2]+artistSales[2][2]+artistSales[3][2]+artistSales[4][2];

System.out.println("Artist Name        DVD Sales        Blu Ray Sales        CD Sales"
        +"\n________________________________________________________________________"
        +"\n"+artistNames[0]+"          "+artistSales[0][0]+"           "+artistSales[0][1]+"               "+artistSales[0][2]
+"\n"+artistNames[1]+"        "+artistSales[1][0]+"           "+artistSales[1][1]+"               "+artistSales[1][2]
+"\n"+artistNames[2]+"         "+artistSales[2][0]+"           "+artistSales[2][1]+"               "+artistSales[2][2]
+"\n"+artistNames[3]+"       "+artistSales[3][0]+"           "+artistSales[3][1]+"               "+artistSales[3][2]
+"\n"+artistNames[4]+"            "+artistSales[4][0]+"           "+artistSales[4][1]+"               "+artistSales[4][2]
+"\n"+"________________________________________________________________________"
+"\n"+"     Total"+"         "+colSum+"          "+colSum1+"              "+colSum2);

for(int index = 0; index < 6;index++ ) {
     
  System.out.print("Please Enter a Number between 0 and 6 :\n");
  int artistPostion=Integer.parseInt(console.nextLine());  
  artistPostion=artistPostion-1;
  
  

switch(artistPostion){
      case 1:
         try{
             }catch(Exception e){
                 System.out.println("You entered an invalid integer!!");
         } break;
}

  /*checking the condition if index is in between 0 and 5*/
  if(artistPostion>=0 && artistPostion<=4){    
  System.out.println("Artist Name: "+artistNames[artistPostion]);
   System.out.printf("%-20s%-10d\r\n","CD",artistSales[artistPostion][0]);
   System.out.printf("%-20s%-10d\r\n","DVD",artistSales[artistPostion][1]);
   System.out.printf("%-20s%-10d\r\n","Blue-Ray",artistSales[artistPostion][2]);
  
   rowSum=artistSales[artistPostion][0]+artistSales[artistPostion][1]+artistSales[artistPostion][2];
   System.out.printf("%-20s%-10d\r\n","Total Sales: ",rowSum); 
  
  }
  else if(artistPostion <0){
  System.out.println("You entered an negative integer!!"); 
  break;
}
  else {
  {
   System.out.println("You entered an invalid integer!!");
  }
  }
}
 }
    }
    
 

   