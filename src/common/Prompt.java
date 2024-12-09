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

   static Scanner keyboard = new Scanner(System.in);

   public static String getText(String message)
   {
      System.out.print("\033[36m" + message + "\033[0m");
      String input = keyboard.nextLine();
      while (input.trim().isEmpty())
      {
         System.out.println("Empty input, please try again.");
         System.out.print(message);
         input = keyboard.nextLine();
      }
      return input;
   }//getText

   public static int getInt(String message)
   {
      System.out.print(message);
      while (!keyboard.hasNextInt())
      {
         System.out.println("Invalid input. Please input an integer value.");
         keyboard.next();
         System.out.print(message);
      }
      int result = keyboard.nextInt();
      keyboard.nextLine();
      return result;
   }//getText

   public static double getDouble(String message)
   {
      System.out.print(message);
      while (!keyboard.hasNextDouble())
      {
         System.out.println("Invalid input. Please enter a valid number.");
         keyboard.next();
         System.out.print(message);
      }
      double result = keyboard.nextDouble();
      keyboard.nextLine();
      return result;
   }

   public static String getDateText(String message, String dateFormat)
   {
      String birthDateString = Prompt.getText(message);

      while (!isValidDate(birthDateString, dateFormat))
      {
         System.out.println("Invalid date format. Please enter a valid date in the format " + dateFormat);
         birthDateString = Prompt.getText(message);
      }

      return birthDateString;
   }

   private static boolean isValidDate(String birthDateString, String dateFormat)
   {
      DateFormat sdf = new SimpleDateFormat(dateFormat);
      sdf.setLenient(false);
      try
      {
         Date date = sdf.parse(birthDateString);
         return true;
      } catch (ParseException e)
      {
         return false;
      }
   }

   public static char getChar(String message)
   {
      System.out.print(message);
      return keyboard.nextLine().charAt(0);
   }//getChar

   public static void setText(String message, String patientUniqueNumber)
   {
      System.out.println(message + patientUniqueNumber);
   }

}//class
