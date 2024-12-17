/****
 ***** Created by Eduardo González Jaimes on 18/11/24
 ***** Class to test the bot functionality (Bot class).
 ****/

package bot;

import common.Helper;
import data.Config;
import data.Data;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import static bot.Bot.uploadNewfile;
import static data.Write.replaceLine;

public class BotTest
{
   public static void main(String[] args) throws IOException, InterruptedException
   {
      // Declare variable
      String prompt = "Give me a summary of the attached document";

      // Get the PDF identifier from the configuration file
      String pdfIdentifier = Data.getData(Config.getDataFile(), "pdfIdentifierSurvey");

//      // Display the PDF identifier (identifier of the document to be analyzed)
//      System.out.println("The PDF identifier is: " + pdfIdentifier);
//
//      // Create a new bot object with the PDF identifier and prompt
//      Bot chat = new Bot(pdfIdentifier, prompt);
//
//      // Call the getResponse method to get the response from the AI and display it
//      System.out.println(chat.getResponse());

      String expirationDayInString = Data.getData(Config.getDataFile(), "expirationDate");
      System.out.println("Expiration date is: " + expirationDayInString);

      if (expirationDayInString != null)
      {
         Date today = Helper.getCurrentDate();
         System.out.println("Today's date is: " + today);

         //SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
         Date expirationDay = Helper.dateFromString(expirationDayInString, "yyyy-MM-dd");
         System.out.println("Expiration date is: " + expirationDay);

         if (expirationDay.compareTo(today) >= 0)
         {
            System.out.println("The document has not expired");
         }//if
         else
         {
            System.out.println("The document has expired");

//            // Upload a new file
//            String[] result = uploadNewfile("data/diabetes_state.pdf", "diabetes_state.pdf");
//
//            // Check if the file was uploaded successfully, in that case, update the data file
//            if (result != null)
//            {
//               System.out.println("File uploaded successfully");
//               if (replaceLine(Config.getDataFile(), "pdfIdentifierSurvey:" + pdfIdentifier, "pdfIdentifierSurvey:"
//               + result[0])&&
//                       replaceLine(Config.getDataFile(), "expirationDate:" + expirationDay, "expirationDate:" +
//                       result[1]))
//               {
//                  System.out.println("Data updated successfully");
//               }//if
//               else
//               {
//                  System.out.println("Error updating data");
//               }//else
//            }//if
//            else
//            {
//               System.out.println("Error uploading file");
//            }//else

         }//else
      }//if
      else
      {
         System.out.println("The expiration date was not found");
      }//else

   }//main
}//class
