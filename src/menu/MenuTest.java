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

      // Additional information
      //      System.out.println("====================================");
      //      System.out.println("User information:");
      //      menu.printCurrentUserInfo();
      //      System.out.println("====================================");
      //      menu.printCurrentUserType();

      // Call the visitModule method (for get records or create new record for a patient)
      //      menu.visitModule();

      // Call the selfCareModule method (for get self-care recommendations)
      //      menu.selfCareModule();
   }//main
}//class
