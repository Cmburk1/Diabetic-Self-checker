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
   public static void main(String[] args) {

      String email = "john.smith@mageepractice.com";
      String password = "123456";

      String key = Data.getKeyByValue("./data/user.txt", email);

      System.out.println("Key: " + key);

      User user = getUser(key);
      System.out.println("Recorded user data: " + user);

      System.out.println(user.login(password));

   }//main
}//class
