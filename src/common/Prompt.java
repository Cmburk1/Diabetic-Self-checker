package common;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

/****
 ***** Created by pcurr on 11/11/2024
 ***** Prompts to capture values with validation
 *****/

public class Prompt
{
   final private static String COLOR_CYAN = "\033[36m";
   final private static String COLOR_MAGENTA = "\033[35m";
   final private static String COLOR_RESET = "\033[0m";

   static Scanner keyboard = new Scanner(System.in);

   /**
    * Method to get a string from the user
    * @param message - the message to display to the user
    * @return - the string entered by the user
    */
   public static String getText(String message)
   {
      System.out.print(COLOR_CYAN + message + COLOR_RESET);
      String input = keyboard.nextLine();
      while (input.trim().isEmpty())
      {
         System.out.println("Empty input, please try again.");
         System.out.print(message);
         input = keyboard.nextLine();
      }
      return input;
   }// getText

   /**
    * Method to get an integer from the user
    * @param message - the message to display to the user
    * @return - the integer entered by the user
    */
   public static int getInt(String message)
   {
      System.out.print(message);
      while (!keyboard.hasNextInt())
      {
         System.out.println("Invalid input. Please input an integer value.");
         keyboard.next();
         System.out.print(COLOR_CYAN + message + COLOR_RESET);
      }
      int result = keyboard.nextInt();
      keyboard.nextLine();
      return result;
   }// getInt

   /**
    * Method to get a double from the user
    * @param message - the message to display to the user
    * @return - the double entered by the user
    */
   public static double getDouble(String message)
   {
      System.out.print(message);
      while (!keyboard.hasNextDouble())
      {
         System.out.println("Invalid input. Please enter a valid number.");
         keyboard.next();
         System.out.print(COLOR_CYAN + message + COLOR_RESET);
      }
      double result = keyboard.nextDouble();
      keyboard.nextLine();
      return result;
   }// getDouble

   /**
    * Method to get a date from the user.
    * The date is validated against the date format provided.
    * @param message - the message to display to the user
    * @param dateFormat - the format of the date to validate against
    * @return - the date entered by the user
    */
   public static String getDateText(String message, String dateFormat)
   {
      String birthDateString = Prompt.getText(message);

      while (!isValidDate(birthDateString, dateFormat))
      {
         System.out.println("Invalid date format. Please enter a valid date in the format " + dateFormat);
         birthDateString = Prompt.getText(COLOR_CYAN + message + COLOR_RESET);
      }

      return birthDateString;
   }// getDateText

   /**
    * Method to validate a date against a date format
    * @param date - the date to validate
    * @param dateFormat - the format of the date to validate against
    * @return - true if the date is valid, false otherwise
    */
   private static boolean isValidDate(String date, String dateFormat)
   {
      DateFormat sdf = new SimpleDateFormat(dateFormat);
      sdf.setLenient(false);
      try
      {
         sdf.parse(date);
         return true;
      } catch (ParseException e)
      {
         return false;
      }
   }// isValidDate

   /**
    * Method to get a character from the user
    * @param message - the message to display to the user
    * @return - the character entered by the user
    */
   public static char getChar(String message)
   {
      System.out.print(COLOR_CYAN + message + COLOR_RESET);
      return keyboard.nextLine().charAt(0);
   }// getChar

   /**
    * Method to show an application message
    * @param message - the message to display to the user
    */
   public static void showApplicationMessage(String message)
   {
      System.out.println(COLOR_MAGENTA + message + COLOR_RESET);
   }// showApplicationMessage

}//class
