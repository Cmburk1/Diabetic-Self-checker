/****
 ***** Created by Ronan Meenan on 26/11/24
 ***** Program to store and verify input from the User package via hashing
 ***** Uses a colour prompt to display messages to the user
 ***** Reference: https://bharathkalyans.hashnode.dev/how-to-style-java-console-output
 *****/

package common;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class Prompt
{
   // Declare colours for the prompt messages
   final private static String COLOUR_CYAN = "\033[36m";
   final private static String COLOUR_MAGENTA = "\033[35m";
   final private static String COLOUR_RESET = "\033[0m";

   // Set up a scanner object to read input
   static Scanner keyboard = new Scanner(System.in);

   /**
    * Method to capture and validate a String value from the user
    *
    * @param message - the message to display to the user
    * @return - the string entered by the user
    */
   public static String getText(String message)
   {
      // Display prompt and read input
      showPromptMessage(message, COLOUR_CYAN);
      String input = keyboard.nextLine();

      // Ensure the text value is not empty iterating until a valid text value is entered
      while (input.trim().isEmpty())
      {
         showApplicationMessage("Empty input, please try again.");
         showPromptMessage(message, COLOUR_CYAN);
         input = keyboard.nextLine();
      }//while

      // Return the valid input
      return input;
   }//getText

   /**
    * Method to get an integer from the user
    *
    * @param message - the message to display to the user
    * @return - the integer entered by the user
    */
   public static int getInt(String message)
   {
      // Display prompt
      showPromptMessage(message, COLOUR_CYAN);

      // Ensure the integer value is valid iterating until a valid integer is entered
      while (!keyboard.hasNextInt())
      {
         showApplicationMessage("Invalid input. Please input an integer value.");
         keyboard.next();
      }//while
      int result = keyboard.nextInt();

      // Clear the buffer
      keyboard.nextLine();

      // Return the valid result
      return result;
   }//getInt

   /**
    * Method to get a double from the user
    *
    * @param message - the message to display to the user
    * @return - the double entered by the user
    */
   public static double getDouble(String message)
   {
      // Display prompt
      showPromptMessage(message, COLOUR_CYAN);

      // Ensure the double value is valid iterating until a valid double is entered
      while (!keyboard.hasNextDouble())
      {
         showApplicationMessage("Invalid input. Please enter a valid number.");
         keyboard.next();
         showPromptMessage(message, COLOUR_CYAN);
      }//while
      double result = keyboard.nextDouble();

      // Clear the buffer
      keyboard.nextLine();

      // Return the valid result
      return result;
   }//getDouble

   /**
    * Method to get a date from the user.
    * The date is validated against the date format provided.
    *
    * @param message    - the message to display to the user
    * @param dateFormat - the format of the date to validate against
    * @return - the date entered by the user
    */
   public static String getDateText(String message, String dateFormat)
   {
      // Initially input as a string
      String birthDateString = Prompt.getText(message);

      // Ensure the input is in a valid date format
      while (!isValidDate(birthDateString, dateFormat))
      {
         showApplicationMessage("Invalid date format. Please enter a valid date in the format " + dateFormat);
         birthDateString = Prompt.getText(COLOUR_CYAN + message + COLOUR_RESET);
      }//while

      // Return the valid input
      return birthDateString;
   }//getDateText

   /**
    * Method to validate a date against a date format
    *
    * @param date       - the date to validate
    * @param dateFormat - the format of the date to validate against
    * @return - true if the date is valid, false otherwise
    */
   private static boolean isValidDate(String date, String dateFormat)
   {
      // Declare a date format for specified format
      DateFormat sdf = new SimpleDateFormat(dateFormat);

      // Try parsing the date, if it fails return false
      try
      {
         sdf.parse(date);
         return true;
      } catch (ParseException e)
      {
         return false;
      }//try-catch
   }//isValidDate

   /**
    * Method to get a character from the user
    *
    * @param message - the message to display to the user
    * @return - the character entered by the user
    */
   public static char getChar(String message)
   {
      // Display prompt message to user
      showPromptMessage(message, COLOUR_CYAN);

      // Return the first character of the inputted string
      return keyboard.nextLine().charAt(0);
   }//getChar

   /**
    * Method to show a prompt message with a specified colour
    *
    * @param message - the message to display to the user
    * @param colour  - the colour to display the message in
    */
   private static void showPromptMessage(String message, String colour)
   {
      // Display the message in the specified colour
      System.out.print(colour + message + COLOUR_RESET);
   }//showPromptMessage

   /**
    * Method to show an application message with a specified colour
    *
    * @param message - the message to display to the user
    */
   public static void showApplicationMessage(String message)
   {
      // Display the message in magenta
      showPromptMessage(message, COLOUR_MAGENTA + "\n");
   }//showApplicationMessage
}//class
