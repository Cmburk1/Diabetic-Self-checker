package menu;

/****
 ***** Created by Eduardo González Jaimes on 12/6/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class MenuTest
{
   public static void main(String[] args)
   {


      // Create a new Menu object
      Menu menu = new Menu();

      menu.showHeader();

      // Call the userModule method (for registration or login)
      menu.userModule();

      // Displays additional information
      System.out.println("====================================");
      System.out.println("User information:");
      menu.printCurrentUserInfo();
      System.out.println("====================================");

      // Displays the type of user logged in
      System.out.println(menu.getLoggedUserType());

      // Check if the user is logged in
      if (menu.isLogged())
      {
         // Check if the user is a doctor or a patient to call the corresponding method
         if ("Doctor".equals(menu.getLoggedUserType()))
         {
            // Call the doctorModule method (for get doctor information)
            menu.showHeader();
            menu.doctorModule();
         } else
         {
            // Call the patientModule method (for get patient information)
            menu.showHeader();
            menu.patientModule();
         }
      } else
      {
         // If the user is not logged in, show the header again
         menu.showHeader();
      }

      // Call the selfCareModule method (for get self-care recommendations)
      //      menu.selfCareModule();
   }//main
}//class
