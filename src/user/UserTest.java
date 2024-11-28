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

//      Scanner keyboard = new Scanner(System.in);
//
//      System.out.println("=================================================================================");
//      System.out.println("                    WELCOME TO COM-809 DIABETES SELF-CHECKER                     ");
//      System.out.println("=================================================================================");
//      System.out.println();
//      char usertype = Prompt.getChar("-Are you a Patient or Doctor? (Enter P for Patient or D for Doctor): ");
//
//      String name = Prompt.getText("-Please provide your name: ");
//
//      //declareUser
//      String userID;
//
//      //ifStatement to branch out between Patient and Doctor subclasses
//      if(usertype == 'P' || usertype == 'p'){
//
//         Date birthDate = Prompt.getDate("-Please provide your birthdate (dd/MM/yyyy): ", "dd/MM/yyyy");
//         Patient patient = new Patient("Patient", name, birthDate);
//         System.out.println("Your Patient ID is: " + patient.getId());
//      }
//      else if(usertype == 'D' || usertype == 'd'){
//         String practice = Prompt.getText("-Please provide your practice: ");
//         Doctor doctor = new Doctor("Doctor", name, practice);
//         System.out.println("Your Patient ID is: " + doctor.getId());
//      }
//      else{
//         System.out.println("Invalid selection.");
//         usertype = Prompt.getChar("-Are you a Patient or Doctor? (Enter P for Patient or D for Doctor): ");
//         return;
//      }
//
//      //closeScanner
//      keyboard.close();


      String email = "john.smith@mageepractice.com";
      String password = "123456";

      String key = Data.getKeyByValue("./data/user.txt", email);

      System.out.println("Key: " + key);

      User user = getUser(key);
      System.out.println("Recorded user data: " + user);

      System.out.println(user.login(password));

   }//main
}//class
