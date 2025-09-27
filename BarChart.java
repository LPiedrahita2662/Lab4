import java.util.Random;
/**
 * BarChart does the following:
 * 1) Generates 3 random number from 0 to 999 and assigns it to three variables.
 * 2) Uses if statements and for loops to determine if numbers are greater than 100.
 * 3) If greater than 100, prints number of asterices for each 100 in each of the numbers.
 * 
 * @author Luke Piedrahita
 * @version v1.1
 * @since 9/27/2025
 */

public class BarChart
{
    public static void main(String[] args)
    {
      int first, second, third;
      
      Random generator = new Random();
      
      first = generator.nextInt(1000);
      second = generator.nextInt(1000);
      third = generator.nextInt(1000);
      
      System.out.println("Number 1 is: " + first);
      System.out.println("Number 2 is: " + second);
      System.out.println("Number 3 is: " + third);
      System.out.println("NUMBER BAR CHART");
      System.out.print("Number 1: ");
      
      if (first < 100)
      {
          System.out.print("<100 no stars");
      }
      else
      {
          for(int i = 1; i <= first/100; i++)
          {
              System.out.print("*");
          }
          System.out.println();
      }
      
      System.out.print("Number 2: ");
      if (second < 100)
      {
          System.out.print("<100 no stars");
      }
      else
      {
          for(int i = 1; i <= second/100; i++)
          {
              System.out.print("*");
          }
          System.out.println();
      }
      
      System.out.print("Number 3: ");
      if (third < 100)
      {
          System.out.print("<100 no stars");
      }
      else
      {
          for(int i = 1; i <= third/100; i++)
          {
              System.out.print("*");
          }
          System.out.println();
      }
    }
}