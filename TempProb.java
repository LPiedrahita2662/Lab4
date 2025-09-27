import java.util.Scanner;
/**
 * Temp Prob does the following:
 * 1) Prompts the user to enter a temp, a space, and a letter.
 * 2) Checks if the letter is a C for Celcius or an F for Fahrenheit, if not then asks for the letter again.
 * 3) Converts the temperature either to Celcius or Fahrenheit depending on which one was entered.
 * 4) Prints the convereted temperature and prompts user if they want to try another temperature.
 * 
 * @author Luke Piedrahita
 * @version v1.1
 * @since 9/27/2025
 */

public class TempProb
{
    public static void main(String[] args)
    {
        char inputUnit;
        double temp, convertedTemp;
        String selection;
        
        Scanner keyboard = new Scanner(System.in);
        
        do{
            System.out.print("\nType a temperature, a space, and then a letter: ");
            
            temp = keyboard.nextDouble();
            inputUnit = keyboard.next().toUpperCase().charAt(0);
            
            while (!(inputUnit == 'C'||inputUnit == 'F'))
            {
                System.out.print("Please Enter a C or F: ");
                inputUnit = keyboard.next().toUpperCase().charAt(0);
            }
            if(inputUnit == 'F')
            {
                convertedTemp = (temp - 32) * (5.0/9); 
                System.out.printf("%.1f C\n", convertedTemp);
            }
            else
            {
                convertedTemp = (temp * 9.0/5) + 32; 
                System.out.printf("%.1f F\n", convertedTemp);
            }
            
            System.out.printf("Do you want to compute another temperature?: ");
            selection = keyboard.next();
        } while (selection.equals("Yes"));
    }
}