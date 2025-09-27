import javax.swing.JOptionPane;
/**
 * ProgChall5 does the following:
 * 1) Prompts the user to enter a string and a character to be assessed.
 * 2) Uses a for loop and if statement to count the number of times the character appears in the string.
 * 3) Prints the number of times the character appears using the count integer.
 * 
 * @author Luke Piedrahita
 * @version v1.1
 * @since 9/27/2025
 */

public class ProgChall5
{
    public static void main(String[] args)
    {
        String s_input, c_input;
        char input;
        int count = 0;
        
        s_input = JOptionPane.showInputDialog("Enter a String: ");
        c_input = JOptionPane.showInputDialog("Enter the char to be assessed: ");
        
        c_input = c_input.trim();
        
        input = c_input.charAt(0);
        
        for(int i = 0; i <= s_input.length()-1; i++)
        {
            if (s_input.charAt(i) == input)
            {
                count++;
            }
        }
        JOptionPane.showMessageDialog(null, "In the phrase: " + s_input +
                                      "\nThere are " + count + " " + c_input + "'s");
    }
}