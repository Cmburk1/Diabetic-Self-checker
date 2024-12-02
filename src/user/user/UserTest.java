package user;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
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
      //Scanner
      Scanner keyboard = new Scanner(System.in);

      // Declare variables
      String name;
      String email;
      String password;
      boolean newRegistration = true;

      //WELCOME SCREEN PROMPT
      System.out.println("Welcome to Login Portal");
      System.out.println("----------------------------------");
      char newUser = Prompt.getChar("Are you a new user? (Y/N): ");
      newUser = Character.toUpperCase(newUser);

      //TEST EXISTING USER LOGIN
      if(newUser != 'Y') {
         email = Prompt.getText("Please enter email address: ");
         password = Prompt.getText("Please enter password: ");
         newRegistration = false;

         // Get the key for the user
         String key = Data.getKeyByValue("./data/user.txt", email);
         System.out.println("Key: " + key + "\n");

         // Test for the getUser method
         User user = getUser(key);
         System.out.println(user + "\n");

         // Test for the login method
         boolean login = user.login(password);
         if (login) {
            System.out.println("Login successful");
         } else {
            System.out.println("Login failed");
         }
      }//if


      //New Registration
      if (newRegistration) {
         System.out.println("Please register ");
         System.out.println("----------------");
         email = Prompt.getText("Please provide email address: ");
         password = Prompt.getText("Please select password (6 alphanumeric chars) : ");
         String type = Prompt.getText("Are you Doctor or Patient? (Patient/ Doctor): ");

         User user = null;

         String additionalInfo = "";
         if (type.equalsIgnoreCase("PATIENT")) {
            name = Prompt.getText("Please confirm patient name: ");
            String birthDateString = Prompt.getText("Please enter your date of birth (dd/MM/yyyy): ");

            //parse
            Date birthDate = null;

            try {
               birthDate = new SimpleDateFormat("dd/MM/yyyy").parse(birthDateString);
               additionalInfo = birthDateString;
            } catch (Exception e) {
               System.out.println("Invalid date format, please try again.");
               System.exit(1);
            }//tryCatch

            user = new Patient("Patient", name, birthDate);
            user.email = email;
            user.passwordHash = password;

         } else if (type.equalsIgnoreCase("DOCTOR")) {
            name = Prompt.getText("Please confirm your practicing GP name: ");
            String practice = Prompt.getText("Please enter your practice: ");
            additionalInfo = practice;

            user = new Doctor("Doctor", name, additionalInfo);
            user.email = email;
            user.passwordHash = password;

         } else{
            System.out.println("Invalid user type. Please try again.");
            System.exit(1);
         }//else

         //Register new user
         user.register(additionalInfo);
      }//if

      //close Scanner
      keyboard.close();
   }//main
}//class
