/****
 ***** Created by Group 2 on 18/11/2024
 ***** Diabetes Application
 *****/

import menu.Menu;

public class Main
{
   public static void main(String[] args)
   {
      // Declare variables
      boolean exit = false;

      // Create a new Menu object
      Menu menu = new Menu();

      while (!exit)
      {
         System.out.println("====================================");

         // Show the header of the application
         System.out.println("Welcome to the Diabetes Application");
         menu.showHeader();
         // Call the userModule method (for registration or login)
         if (!menu.isLogged())
         {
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
