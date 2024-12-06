package menu;

import common.Crypto;
import common.Prompt;
import data.Data;
import user.User;
import visit.Visit;

import java.util.Scanner;

/****
 ***** Created by Ciaran on 28/11/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class Menu
{

   private Scanner keyboard;
   private String patientId = "text";
   private int doctorId = 0;
   private int specialistId = 0;

   private static User loggedUser;
   private String email, password;

   public Menu()
   {
      keyboard = new Scanner(System.in);
   }//menu

   public void mainMenu()
   {
      int choice;

      //show options
      do
      {
         System.out.println("\n1. Patient Login");
         System.out.println("2. Doctor Login");
         System.out.println("3. Consultant Login");
         System.out.println("4. Register as new patient");
         System.out.println("5. Continue as guest");
         System.out.println("6. View Patient Records");
         System.out.println("7. Exit");

         //prompt user for choice
         System.out.println("\nPlease choose an option: ");
         //read choice
         choice = keyboard.nextInt();
         keyboard.nextLine();
         //show algorithm
         switch (choice)
         {
            case 1:
               patientLogin();
               break;
            case 2:
               doctorLogin();
               break;
            case 3:
               consultantLogin();
               break;
            case 4:
               registerPatient();
               break;
            case 5:
               continueAsGuest();
               break;
            case 6:
               recordVisit();
               break;
            case 7:
               System.out.println("You have chosen to exit the application");
            default:
               System.out.println("\nInvalid choice");
         }//switch

      } while (choice != 7);

      keyboard.close();
   }

   private void viewPatientRecords()
   {
      System.out.println("Viewing patient records....");
   }//viewingPatientRecords

   private void patientLogin()
   {
      System.out.println("\nPlease enter your Patient number: ");
      patientId = keyboard.nextLine();
      System.out.println("Patient ID entered: " + patientId);


      // Further processing for patient login
   }//patientLogin

   private void doctorLogin()
   {
      System.out.println("Please enter your doctor's ID: ");
      doctorId = keyboard.nextInt();
      keyboard.nextLine();
      System.out.println("Doctor ID entered: " + doctorId);
      // Further processing for doctor login
   }//doctorLogin

   private void consultantLogin()
   {
      System.out.println("Please enter your Specialist ID: ");
      specialistId = keyboard.nextInt();
      keyboard.nextLine();
      System.out.println("Specialist ID entered: " + specialistId);
      // Further processing for consultant login
   }//consultantLogin

   private void registerPatient()
   {
      System.out.println("You have chosen to register");
      // Further processing for patient registration
   }//registerPatient

   private void continueAsGuest()
   {
      System.out.println("Continue as guest");
      // Further processing for guest access
   }//continueAsGuest

   private void recordVisit1()
   {
      System.out.println("Recording a new visit...");
      System.out.println("Enter Visit ID: ");
      int visitId = keyboard.nextInt();
      keyboard.nextLine();

      System.out.println("Enter Patient ID: ");
      int patientId = keyboard.nextInt();
      keyboard.nextLine();

      System.out.println("Enter Doctor ID: ");
      int doctorId = keyboard.nextInt();
      keyboard.nextLine();

      System.out.println("Enter Date (YYYY-MM-DD): ");
      String date = keyboard.nextLine();

      System.out.println("Enter Time (HH:MM): ");
      String time = keyboard.nextLine();

      System.out.println("Enter Diabetic Type: ");
      int diabeticType = keyboard.nextInt();
      keyboard.nextLine();

      System.out.println("Enter Blood Glucose Level: ");
      double bloodGlucose = keyboard.nextDouble();
      keyboard.nextLine();

      System.out.println("Enter Foot Temperature: ");
      double footTemperature = keyboard.nextDouble();

      System.out.println("Enter Recommendation: ");
      String recommendation = keyboard.nextLine();

      System.out.println("Enter Alert: ");
      String alert = keyboard.nextLine();

      System.out.println("Enter Notes: ");
      String notes = keyboard.nextLine();

      System.out.println("Visit recorded successfully!");

//       Visit visit = new Visit(visitId, patientId, doctorId, date, time, diabeticType, bloodGlucose,
//               footTemperature, recommendation, alert, notes);
      Visit visit = new Visit();
      //visit.evaluatePatient();
      System.out.println(visit);
   }//recordVisit

   public void printCurrentUserInfo()
   {
      System.out.println(loggedUser);
   }

   public void printCurrentUserType()
   {
      System.out.println("User type: " + loggedUser.getType());
   }

   public void visitModule()
   {
      //declare variable
      int registerModuleChoice;

      registerModuleChoice = Prompt.getInt("""
              1. Create a new record
              2. View patient records
              3. Return
              Please choose an option:\s""");

      if (registerModuleChoice == 1)
      {
         recordVisit();
      } else if (registerModuleChoice == 2)
      {
         viewPatientRecords();
      } else
      {
         System.out.println("Invalid choice");
      }
   }

   public void recordVisit()
   {
      Visit newVisit = new Visit();
      newVisit.registerMetrics(loggedUser.getId());
      newVisit.printMetrics();
   }

   public void showHeader()
   {
      String title = """
              ######                                                   #                 \s
              #     # #   ##   #####  ###### ##### ######  ####       # #   #####  ##### \s
              #     # #  #  #  #    # #        #   #      #          #   #  #    # #    #\s
              #     # # #    # #####  #####    #   #####   ####     #     # #    # #    #\s
              #     # # ###### #    # #        #   #           #    ####### #####  ##### \s
              #     # # #    # #    # #        #   #      #    #    #     # #      #     \s
              ######  # #    # #####  ######   #   ######  ####     #     # #      #     \s
                                                                                         \s
              """;
      System.out.println(title);
   }

   public void userModule()
   {
      // Declare variable
      int userModuleChoice;

      // Prompt for email and check if user is registered
      email = Prompt.getText("Please enter your email address: ");
      String key = Data.getKeyByValue("./data/user.txt", email);

      // Validate if the user is found into the data
      if (key != null)
      {
         // Call the getUser static method from the class User
         loggedUser = User.getUser(key);

         // Check if the user is found (after finding the key)
         if (loggedUser == null)
         {
            System.out.println("User not found");
         } else
         {
            // Call the loginSubmodule private method
            loginSubmodule();
         }
      } else
      {
         userModuleChoice = getChoice(new String[]{"Register", "Exit"});
         switch (userModuleChoice)
         {
            case 1 -> registerSubmodule();
            case 2 -> System.out.println("You have chosen not to register. Exiting the application");
         }
      }
   }// userModule

   private void loginSubmodule()
   {

      // Display welcome message and prompt for password
      password = Prompt.getText("Please enter your password: ");

      // Check if the password is correct
      if (User.login(email, password))
      {
         System.out.println("Login successful!");
         System.out.println("Welcome " + loggedUser.getName());
         loggedUser = User.getUser(Data.getKeyByValue("./data/user.txt", email));
      } else
      {
         System.out.println("Invalid password");
      }
   }// loginSubmodule

   private void registerSubmodule()
   {
      // Declare variables
      int userTypeChoice;
      String additionalInfo = "";

      // Prompt for name, and new password and generate the hash of the password
      String name = Prompt.getText("Name: ");
      password = getInitialPassword();
      String passwordHash = Crypto.generateHash(password);

      // Prompt for user type and for the additional information (date of birth or practice)
      userTypeChoice = getChoice(new String[]{"Patient", "Doctor"});
      additionalInfo = switch (userTypeChoice)
      {
         case 1 -> Prompt.getDateText("Please enter your date of birth (dd/MM/yyyy): ", "dd/MM/yyyy");
         case 2 -> Prompt.getText("Please enter your practice: ");
         default -> additionalInfo;
      };

      // Register the user saving his data into the file
      try
      {
         User newUser = new User(name, "Patient", email, passwordHash);

         // Call the registerUser method from the User class
         if (newUser.registerUser(additionalInfo))
         {
            System.out.println("User successfully registered!");

            // Set the new registered user as the logged user
            loggedUser = newUser;
         } else
         {
            System.out.println("Registration failed, please restart application and try again.");
         }

      } catch (Exception e)
      {
         System.out.println("Error creating new patient: " + e.getMessage());
      }
   }// registerSubmodule

   private static int getChoice(String[] options)
   {
      int choice;
      for (int i = 0; i < options.length; i++)
      {
         System.out.println((i + 1) + ". " + options[i]);
      }
      choice = Prompt.getInt("Please choose an option: ");

      if (choice < 1 || choice > options.length)
      {
         System.out.println("Invalid choice");
         return getChoice(options);
      }

      return choice;
   }// getChoice

   private static String getInitialPassword(){
      String password = Prompt.getText("Please enter your password: ");

      while (password.length() < 6)
      {
         System.out.println("Password must be at least 6 characters long");
         password = Prompt.getText("Please enter your password: ");
      }

      if (!password.equals(Prompt.getText("Please confirm your password: "))){
         System.out.println("Passwords do not match");
         getInitialPassword();
      }

      return password;
   }

}//class
