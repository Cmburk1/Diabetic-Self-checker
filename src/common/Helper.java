/****
 ***** Created by Ronan Meenan on 26/11/24
 ***** Class for common methods over the application.
 ***** It contains a method to convert a string to a date and a method to convert a date to a string.
 *****/

package common;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Helper
{
   // Set a SimpleDateFormat object to format the date
   private static final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

   /**
    * Method to convert a string to a date
    *
    * @param date - the date to convert
    * @return - the date object
    */
   public static Date dateFromString(String date)
   {
      // Attempt to parse the date string, in case of error return null
      try
      {
         // Return the parsed date
         return sdf.parse(date);
      } catch (ParseException e)
      {
         // Display the error message and return null
         Prompt.showApplicationMessage("Error parsing date");
         return null;
      }//try-catch
   }//dateFromString

   /**
    * Method to convert a string to a date
    *
    * @param date - the date to convert
    * @return - the date object
    */
   public static Date dateFromString(String date, String format)
   {
      SimpleDateFormat sdf = new SimpleDateFormat(format);

      // Attempt to parse the date string, in case of error return null
      try
      {
         // Return the parsed date
         return sdf.parse(date);
      } catch (ParseException e)
      {
         // Display the error message and return null
         Prompt.showApplicationMessage("Error parsing date");
         return null;
      }//try-catch
   }//dateFromString

   /**
    * Method to convert a date to a string
    *
    * @param birthDate - the date to convert
    * @return - the date as a string
    */
   public static String dateToString(Date birthDate)
   {
      // Return the formatted date
      return sdf.format(birthDate);
   }//dateToString

   public static Date getCurrentDate()
   {
      return new Date();
   }
}//class
