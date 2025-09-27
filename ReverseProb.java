import java.util.Scanner;
/**
 * ReverseProb does the following:
 * 1) Asks the user for a group of words seperated by a space and ending with the word "quit".
 * 2) Goes from the words left to right, using a for loop to reverse the words by seperating the first char and moving it to the back.
 * 3) If the original word is the same as the reverse word, then prints that the word works, if not than prints word doesn't work.
 * 
 * @author Luke Piedrahita
 * @version v1.1
 * @since 9/27/2025
 */

public class ReverseProb
{
    public static void main(String[] args)
    {
        char inputUnit;
        double temp, convertedTemp;
        String original, partial, flippedWord, reverseWord, cont;
        char firstChar;
        original = "";
        
        do{
            Scanner keyboard = new Scanner(System.in);
            System.out.print("Enter words separated by a space ending with the word quit: ");
            
            original = keyboard.next().toLowerCase();
            
            while (!original.equalsIgnoreCase("quit"))
            {
                firstChar = original.charAt(0);
                partial = original.substring(1);
                flippedWord = partial + firstChar;
                
                reverseWord = "";
                
                for (int i = flippedWord.length()-1; i >= 0; i--)
                {
                    reverseWord += flippedWord.charAt(i);
                }
                if(original.equals(reverseWord))
                {
                    System.out.print("\n" + original + " works");
                }
                else
                {
                    System.out.print("\n" + original + " does not work");
                }
                original = keyboard.next().toLowerCase();
            }
            System.out.print("\nEnter yes to process another line? ");
            cont = keyboard.next().toLowerCase();
        } while (cont.equals("yes"));
    }
}