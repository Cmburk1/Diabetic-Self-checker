/****
 ***** Created by Eduardo Gonzalez on 26/11/24
 ***** Class for common methods
 *****/

package common;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Helper
{
   public static Date dateFromString(String date)
   {
      try
      {
         return new SimpleDateFormat("dd/MM/yyyy").parse(date);
      } catch (ParseException e)
      {
          Prompt.showApplicationMessage("Error parsing date");
         return null;
      }
   }//dateFromString

   public static String dateToString(Date birthDate)
   {
      return new SimpleDateFormat("dd/MM/yyyy").format(birthDate);
   }
}//class
