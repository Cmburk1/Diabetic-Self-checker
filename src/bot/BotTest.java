/****
 ***** Created by Eduardo González Jaimes on 18/11/24
 ***** Class to test the bot functionality (Bot class).
 ****/

package bot;

import common.Helper;
import data.Config;
import data.Data;

import java.io.IOException;
import java.util.Date;

import static bot.Bot.uploadNewfile;
import static data.Write.replaceLine;

public class BotTest
{
   public static void main(String[] args) throws IOException, InterruptedException
   {
      // Declare variables
      String prompt = "Give me a summary of the attached document";
      boolean replacePdfIdentifier, replaceExpirationDate;

      // Get the PDF identifier from the configuration file
      String pdfIdentifier = Data.getData(Config.getDataFile(), "pdfIdentifierSurvey");
//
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

      // Check if the expiration date is not null
      if (expirationDayInString != null)
      {
         // Get the current date
         Date today = Helper.getCurrentDate();
         System.out.println("Today's date is: " + today);

         // Transform the expiration date from string to date
         Date expirationDay = Helper.dateFromString(expirationDayInString, "yyyy-MM-dd");
         System.out.println("Expiration date is: " + expirationDay);

         // Check if the expiration date is greater or equal to the current date
         if (expirationDay != null && expirationDay.compareTo(today) >= 0)
         {
            // Display message
            System.out.println("The document has not expired");
         }//if
         else
         {
            // Display message
            System.out.println("The document has expired");

            // Due to the expiration of the document, upload a new file
            String[] result = uploadNewfile("data/diabetes_state.pdf", "diabetes_state.pdf");

            // Check if the file was uploaded successfully, in that case, update the data file
            if (result != null)
            {
               // Display message
               System.out.println("File uploaded successfully");

               // Update the data file with the new PDF identifier and expiration date
               replacePdfIdentifier = replaceLine(Config.getDataFile(), "pdfIdentifierSurvey:" + pdfIdentifier,
                       "pdfIdentifierSurvey:" + result[0]);
               replaceExpirationDate = replaceLine(Config.getDataFile(), "expirationDate:" + expirationDay,
                       "expirationDate:" +
                       result[1]);

               // Check if the data was updated successfully
               if (replacePdfIdentifier && replaceExpirationDate)
               {
                  System.out.println("Data updated successfully");
               }//if
               else
               {
                  // Display message
                  System.out.println("Error updating data");
               }//else
            }//if
            else
            {
               // Display message
               System.out.println("Error uploading file");
            }//else

         }//else
      }//if
      else
      {
         System.out.println("The expiration date was not found");
      }//else

   }//main
}//class
