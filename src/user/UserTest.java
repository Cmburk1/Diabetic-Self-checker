/****
 ***** Created by Paul Curran on 15/11/2024
 ***** Diabetes Application
 *****/

package user;

import common.Crypto;
import data.Config;
import data.Data;

public class UserTest
{
   public static void main(String[] args)
   {
      // Declare variables
      String testEmail = "john.smith@ulster.com";
      String testPassword = "123456";
      User testDoctor = new Doctor("Megan Spencer",
              "Doctor",
              "megan.spencer@outlook.com",
              Crypto.generateHash(testPassword),
              "Waterside Hospital");

      // Get the key for the user
      String key = Data.getKeyByValue(Config.getUserFile(), testEmail);
      System.out.println("The key of the user with email " + testEmail +  " is: " + key + "\n");

      // Test for the getUser method
      User user = User.getUser(key);
      System.out.println("The user with key " + key + " is:");
      System.out.println(user + "\n");

//      // Test for the login method
//      boolean login = User.login(testEmail, testPassword);
//      if (login)
//      {
//         System.out.println("Successful login");
//      } else
//      {
//         System.out.println("Login failed");
//      }
//      System.out.println();
//
//      // Register a new user
//      if (testDoctor.register())
//      {
//         System.out.println("User registered successfully");
//      } else
//      {
//         System.out.println("Error registering user");
//      }
   }//main
}//class
