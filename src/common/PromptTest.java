/****
 ***** Created by Ronan Meenan on 26/11/24
 ***** Program to test Prompt class
 ****/

package common;

public class PromptTest
{
   public static void main(String[] args)
   {
      // Test getText
      // Prompt user to enter string value
      String text = Prompt.getText("Please enter a text value: ");
      // Display valid string value
      System.out.println("Captured Text: " + text + "\n");

      // Test getInt
      // Prompt user to enter integer value
      int number = Prompt.getInt("Please enter an integer value: ");
      // Display valid integer value
      System.out.println("Captured Integer: " + number + "\n");

      // Test getDouble
      // Prompt user to enter double value
      double decimal = Prompt.getDouble("Please enter a decimal value: ");
      // Display valid decimal value
      System.out.println("Captured Decimal: " + decimal + "\n");

      // Test getDate
      // Prompt user to enter date as a string value in the format dd/mm/yyyy
      String date = Prompt.getDateText("Please enter a date (dd/MM/yyyy): ", "dd/MM/yyyy");
      // Display correct date input if valid
      if (date != null)
      {
         System.out.println("Captured Date: " + date + "\n");
      }//if
      // Display error message if incorrect
      else
      {
         System.out.println("Invalid date entered.");
      }//else

      // Test getChar
      // Prompt user to enter a single character value
      char character = Prompt.getChar("Please enter a single character: ");
      // Display valid character value
      System.out.println("Captured Character: " + character + "\n");
   }//main
}//class
