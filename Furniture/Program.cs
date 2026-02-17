using System;

namespace Furniture
{
    class Program
    {
        static decimal DeterminePriceOfTable(int wood)
        {
            if (wood == 1)
                return 100;
            if (wood == 2)
                return 225;
            if (wood == 3)
                return 310;
            return 0;
        }
        static void Main()
        {
            Console.WriteLine("Please select a Option:");
            Console.WriteLine("1. for Pine");
            Console.WriteLine("2. for Oak");
            Console.WriteLine("3. for Mahogany");

            Console.WriteLine();
            Console.Write("Your choice: ");
            int choice = int.Parse(Console.ReadLine());
            Console.WriteLine();


            if (choice >= 1 && choice <= 3)
            {
                if (choice == 1)
                    Console.WriteLine("Wood: Pine");
                else if (choice == 2)
                    Console.WriteLine("Wood: Oak");
                else if (choice == 3)
                    Console.WriteLine("Wood: Mahogany");
            }
            else
                Console.WriteLine("Invalid wood code");


            decimal tablePrice = DeterminePriceOfTable(choice);
            Console.WriteLine("Price of the table: R" + tablePrice);

            Console.ReadKey();
        }
    }
}