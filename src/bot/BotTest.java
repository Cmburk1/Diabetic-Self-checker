/****
 ***** Created by Eduardo González Jaimes on 18/11/24
 ***** Class to test the bot functionality (Bot class).
 ****/

package bot;

import data.Config;
import data.Data;

import java.io.IOException;

public class BotTest
{
   public static void main(String[] args) throws IOException, InterruptedException
   {
      // Declare variable
      String prompt = "Based in the given document and this data, give some recommendations to the user. " +
              "Please don't mention about 'the paper', change references for the document title";

      // Get the PDF identifier from the configuration file
      String pdfIdentifier = Data.getData(Config.getDataFile(), "pdfIdentifierSurvey");

      // Display the PDF identifier
      System.out.println(pdfIdentifier);

      // Create a new bot object with the PDF identifier and prompt
      Bot chat = new Bot(pdfIdentifier, prompt);

      // Call the getResponse method to get the response from the AI and display it
      System.out.println(chat.getResponse());
   }//main
}//class
