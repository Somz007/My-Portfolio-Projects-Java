/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;
/**
 *
 * @author Ashlin
 */
public class DragonKiller {
    
    public static int RemoveSpace(String nameSurname){

        nameSurname = nameSurname.replace(" ","");
        System.out.println(nameSurname);

        return nameSurname.length();
    }

    public static int[] insertionSort(int[] array){
        int z = array.length;  
        for (int i = 1; i < z; i++) {  
            int index = array[i];  
            int l = i-1;  
            while ( (l > -1) && ( array [l] > index ) ) {  
                array [l+1] = array [l];  
                l--;  
            }  
            array[l+1] = index;  
        }
        return array;
    }

    public static int Dragon(int[] ar, int index){
        int first = 0;
        int last = ar.length-1;
        int mid = (first + last)/2;  
        while( first <= last ){  
            if ( ar[mid] < index ){  
                first = mid + 1;     
            }else if ( ar[mid] == index ){  
                return mid;
            }else{  
                last = mid - 1;  
            } 
            
            mid = (first + last)/2;  
        }
        return -1;
    }
    
    public static void main(String args[]) {
        
        Scanner userInput = new Scanner(System.in);
        System.out.print("Enter Your Name & Surname: ");
        String nameSurname = userInput.nextLine();
        
        int[] arrayDragon = new int [RemoveSpace(nameSurname)];
        
        Random randomUserInput = new Random();

        for(int x = 0; x < arrayDragon.length; x++){
            int myRandom = randomUserInput.nextInt(10,51);
            arrayDragon[x] = myRandom;
            if(myRandom%2==1){
                arrayDragon[x] = myRandom;
            }
            else{
                x--;
            }
        }
        
        arrayDragon=insertionSort(arrayDragon);

        System.out.println("Values in arrayDragon");
        for(int x = 0; x < arrayDragon.length; x++){
            System.out.println("Index["+x+"] Value:"+arrayDragon[x]);
        }

        System.out.print("Enter the value you want to search/kill: ");
        int number = userInput.nextInt();
        arrayDragon=insertionSort(arrayDragon);

        int index = Dragon(arrayDragon,number);
        System.out.println("Index["+index+"]");

        if(index!=-1){
            arrayDragon[index]=0;
            System.out.print("arrayDragon: ");
            System.out.println(Arrays.toString(arrayDragon));
            System.out.println("Value Killed: "+number);
        }else{
            System.out.println("The value you searched for was not found.");
            System.out.println(Arrays.toString(arrayDragon));
        }
    }
}
