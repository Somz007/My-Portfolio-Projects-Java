/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author Semeshan
 */
public class NineInts {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        {
            final int intagerNum = 9;
            int[] intagers = {3, 6, 1, 4, 7, 9, 2, 8, 5};
		
            for (int i = 0 ; i < intagerNum-1; ++i)
		for (int x=0 ; x < intagerNum-1; ++x)
                    if (intagers[x] > intagers[x+1])
                        {
                            int med = intagers[x];
                            intagers[x]= intagers [x+1];
                            intagers[x+1]=med;
			}
            System.out.println("Intagers in Ascending order:");
            for (int x=0; x<= intagerNum-1; x++ )
		System.out.print(intagers[x]);
            
            System.out.println("\nIntagers in Descending order:");
            for (int n=0; n<= intagerNum-1; n++ )
		System.out.print(intagers[intagerNum-(1+n)]);
            System.out.print("\n");		
	}
    }
}