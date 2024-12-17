/****
 ***** Created by Eduardo González Jaimes on 18/11/24
 ***** Class to test the bot functionality (Bot class).
 ****/

package bot;

import common.Helper;
import data.Config;
import data.Data;

import java.io.IOException;

public class BotTest
{
   public static void main(String[] args) throws IOException, InterruptedException
   {
      // Declare variables
      String prompt = "Give me a summary of the attached document";

      // Get the PDF identifier from the configuration file
      String pdfIdentifier = Data.getData(Config.getDataFile(), "pdfIdentifierSurvey");

      // Display the PDF identifier (identifier of the document to be analyzed)
      System.out.println("The PDF identifier is: " + pdfIdentifier);

      // Create a new bot object with the PDF identifier and prompt
      Bot chat = new Bot(pdfIdentifier, prompt);

      // Call the getResponse method to get the response from the AI and display it
      System.out.println(chat.getResponse());

      Bot.updateFile();

   }//main
}//class
