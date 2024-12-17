/****
 ***** Created by Eduardo González on 18/11/2024
 ***** Main class for the Diabetes Application
 *****/

import bot.Bot;
import common.Prompt;
import menu.Menu;

public class Main
{
   public static void main(String[] args)
   {
      // Declare variables
      boolean exit = false;

      // Initialise application checking expiration date for the PDF document for the bot
      Prompt.showApplicationMessage("Checking expiration date for the PDF document for the bot...");
      Bot.updateFile();

      // Create a new Menu object
      Menu menu = new Menu();

      // Show the header of the application
      menu.showHeader();

      // Loop to keep the application running until the user decides to exit
      while (!exit)
      {
         // Check if the user is logged in
         if (!menu.isLogged())
         {
            // As the user is not logged in, call the userModule method (for registration or login)
            exit = menu.userModule();
         } else
         {
            // Check if the user is a doctor or a patient to call the corresponding method
            if ("Doctor".equals(menu.getLoggedUserType()))
            {
               // Call the doctorModule method (for get doctor information)
               exit = menu.doctorModule();
            } else
            {
               // Call the patientModule method (for get patient information)
               exit = menu.patientModule();
            }
         }
      }
   }//main
}//class
