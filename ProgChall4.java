import java.util.Scanner;
/**
 * ProgChall4 does the following:
 * 1) Takes an integer input from the user that determines the diamonds longest width in the center.
 * 2) Uses for loops to create the top half of the diamond, printing spaces or asterics in the correct spots.
 * 3) Uses for loops to create the bottom half of the diamond, with the number of asterics decreasing each line.
 * 
 * @author Luke Piedrahita
 * @version v1.1
 * @since 9/27/2025
 */

public class ProgChall4
{
    public static void main(String[] args)
    {
       int width, line, spaces, stars;
       
       Scanner keyboard = new Scanner(System.in);
       System.out.print("Enter a number for the width of the diamond: ");
       width = keyboard.nextInt();
       if (width % 2 == 0)
       {
           width++;
       }
       for (line = 1, spaces = width/2; line <= width/2 + 1; line++, spaces--)
       {
           for(int i = 1; i <= spaces; i++)
           {
               System.out.print(" ");
           }
           for (stars = 1; stars <= line * 2 - 1; stars++)
           {
               System.out.print("*");
           }
           System.out.println();
       }
       for (line = width/2, spaces = 1; line > 0; line--, spaces++)
       {
           for(int i = 1; i <= spaces; i++)
           {
               System.out.print(" ");
           }
           for(stars = 1; stars <= line * 2 - 1; stars++)
           {
                System.out.print("*");
           }
           System.out.println();
       }
    }
}