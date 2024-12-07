package user;

import java.util.Date;
import java.util.Scanner;

import common.Crypto;
import common.Prompt;
import data.Data;

import static user.User.getUser;

/****
 ***** Created by pcurr on 15/11/2024
 ***** DiabetesHealthCheckerApplicatio
 *****/

public class UserTest
{
   public static void main(String[] args)
   {
      // Declare variables
      String testEmail = "james.st@gmail.com";
      String testPassword = "123456";
      User testUser = new User("Megan Spencer",
              "Doctor",
              "megan.spencer@outlook.com",
              Crypto.generateHash(testPassword));

      // Get the key for the user
      String key = Data.getKeyByValue(1, testEmail);
      System.out.println("Key: " + key + "\n");

      // Test for the getUser method
      User user = getUser(key);
      System.out.println(user + "\n");

      // Test for the login method
      boolean login = User.login(testEmail, testPassword);
      if (login)
      {
         System.out.println("Login successful");
      } else
      {
         System.out.println("Login failed");
      }

      // Register a new user
      if (testUser.registerUser("Waterside Hospital"))
      {
         System.out.println("User registered successfully");
      } else
      {
         System.out.println("Error registering user");
      }

   }//main
}//class
