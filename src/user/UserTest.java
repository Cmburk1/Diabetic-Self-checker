package user;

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

public class UserTest {

   public static void main(String[] args) {

      Scanner keyboard = new Scanner(System.in);

      //declare variables
      String name;
      String email;
      String password;
      boolean newRegistration = true;

      //WELCOME SCREEN PROMPT
      System.out.println("Welcome to Login Portal");
      System.out.println("----------------------------------");
      char newUser;

      do {
         newUser = Prompt.getChar("Are you a new user? (Y/N): ");
         newUser = Character.toUpperCase(newUser);

         if (newUser == 'Y') {
            registerUser();
         } else if (newUser == 'N') {
            loginUser();
         } else {
            System.out.println("Invalid value, are you a new user? (Y/N): ");
         }
      } while (newUser != 'Y' && newUser != 'N');
      keyboard.close();
   } // main

   public static void registerUser() {
      // NEW REGISTRATION
      System.out.println("Please register ");
      System.out.println("----------------");
      String email = Prompt.getText("Please provide email address: ");
      String password = Prompt.getText("Please select password (6 alphanumeric chars) : ");
      String passwordHash = Crypto.generateHash(password);
      String type = Prompt.getText("Are you Doctor or Patient? (Patient/ Doctor): ");

      // Create new user
      User user = null;

      String additionalInfo = "";
      if (type.equalsIgnoreCase("PATIENT")) {
         String name = Prompt.getText("Please confirm patient name: ");
         String birthDateString = Prompt.getText("Please enter your date of birth (dd/MM/yyyy): ");

         // parse
         Date birthDate = null;

         try {
            birthDate = new SimpleDateFormat("dd/MM/yyyy").parse(birthDateString);
            additionalInfo = birthDateString;
         } catch (Exception e) {
            System.out.println("Invalid date format, please try again.");
            System.exit(1);
         }

         user = new Patient("Patient", name, birthDate);
         user.email = email;
         user.password = password;
         user.passwordHash = passwordHash;

      } else if (type.equalsIgnoreCase("DOCTOR")) {
         String name = Prompt.getText("Please confirm your practicing GP name: ");
         String practice = Prompt.getText("Please enter your practice: ");
         additionalInfo = practice;

         user = new Doctor("Doctor", name, additionalInfo);
         user.email = email;
         user.password = password;
         user.passwordHash = passwordHash;

      } else {
         System.out.println("Invalid user type. Please try again.");
         System.exit(1);
      }

      // Register new user
      user.register(additionalInfo);
   } // registerUser

   public static void loginUser() {
      // TEST EXISTING USER LOGIN
      String email = Prompt.getText("Please enter email address: ");
      String password = Prompt.getText("Please enter password: ");

      // Get the key for the user
      String key = Data.getKeyByValue("./data/user.txt", email);
      if(key == "Value not found"){
         System.out.println("Those registration details are not in our system, please double check or alternatively please register.");
      }//
      else {
         System.out.println("Key: " + key + "\n");

         // Test for the getUser method
         User user = getUser(key);
         System.out.println();
         System.out.println("User information:\n----------------");
         System.out.println("id:\t\t" + key);
         System.out.println(user + "\n");

         // Test for the login method
         boolean login = user.login(password);
         if (login) {
            System.out.println("Login successful");
         } //if
         else {
            System.out.println("Login failed");
         }//else
      }//else
   } // loginUser
}
