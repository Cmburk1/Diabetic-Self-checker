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
      String email = "james.st@gmail.com";
      String password = "123456";

      // Get the key for the user
      String key = Data.getKeyByValue("./data/user.txt", email);
      System.out.println("Key: " + key + "\n");

      // Test for the getUser method
      User user = getUser(key);
      System.out.println(user + "\n");

      // Test for the login method
      boolean login = User.login(email, password);
      if (login)
      {
         System.out.println("Login successful");
      } else
      {
         System.out.println("Login failed");
      }

   }//main
}//class
