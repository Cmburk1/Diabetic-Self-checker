/****
 ***** Created by Group 2 on 28/11/2024
 ***** Diabetes Application Menu - interface to navigate and manage
 ***** user information. It handles user login, registration and various
 ***** modules for both doctors and patients. This class uses various 
 ***** helper classes and methods for input prompts, data handling,
 ***** and cryptographic operations.
 *****/

package menu;

import common.Crypto;
import common.Helper;
import common.Prompt;
import data.Config;
import data.Data;
import selfcare.Survey;
import selfcare.SurveyBot;
import user.Doctor;
import user.Patient;
import user.User;
import visit.Visit;

import java.util.Date;


public class Menu
{
   // Declare colour constants for console output
   final private static String COLOR_CYAN = "\033[36m";
   final private static String COLOR_MAGENTA = "\033[35m";
   final private static String COLOR_RESET = "\033[0m";
   
   // Declare user-related variables
   private static User loggedUser, guestUser;
   private static Patient visitingPatient;
   private String email, password;
   
   // Constructor
   public Menu()
   {
   }//menu
   
   // Method to print the current logged-in user's information 
   public void printCurrentUserInfo()
   {
      System.out.println(loggedUser);
   }
   // Method to get the type of the logged-in user
   public String getLoggedUserType()
   {
      return loggedUser.getType();
   }

   // Method to show the menu options for a visit (used by the doctor)
   public boolean visitSubmodule()
   {
      // Declare variable
      int registerModuleChoice;

      // Show the options for the visit module
      registerModuleChoice = getChoice(new String[]{"Create a new record", "View patient records", "Exit"});

      // Check the choice and call the corresponding method
      switch (registerModuleChoice)
      {
         case 1 -> recordMetricsSubmodule();
         case 2 -> viewRecordsSubmodule();
         case 3 ->
         {
            return true; // Exit the application
         }
      }

      return false;
   }
   
   // Method to show the application header
   public void showHeader()
   {
      String title = "\033[1;34m" + """
        ######                                                   #                 
        #     # #   ##   #####  ###### ##### ######  ####       # #   #####  ##### 
        #     # #  #  #  #    # #        #   #      #          #   #  #    # #    #
        #     # # #    # #####  #####    #   #####   ####     #     # #    # #    #
        #     # # ###### #    # #        #   #           #    ####### #####  ##### 
        #     # # #    # #    # #        #   #      #    #    #     # #      #     
        ######  # #    # #####  ######   #   ######  ####     #     # #      #     
        """ + "\033[0m";
      System.out.println(title);
   }
   // Method to handle user login and registration
   public boolean userModule()
   {
      // Declare variable
      int userModuleChoice;

      // Prompt for email and check if user is registered
      email = Prompt.getText("Please enter your email address: ");
      String key = Data.getKeyByValue(Config.getUserFile(), email);

      // Validate if the user is found into the data
      if (key != null)
      {
         //Call the getUser static method from the class User
         guestUser = User.getUser(key);

         // Check if the user is found (after finding the key)
         if (guestUser == null)
         {
            System.out.println("User not found");
         } else
         {
            // Call the loginSubmodule private method
            loginSubmodule();
         }
      } else
      {
         // If user not found, offer registration or retry login
         
         userModuleChoice = getChoice(new String[]{"Register", "Try login again", "Exit"});
         switch (userModuleChoice)
         {
            case 1 -> registerSubmodule();
            case 2 -> userModule();
            case 3 ->
            {
               return true;
            }
         }
      }

      return false;
   }// userModule
   
   // Private method to handle user login
   private void loginSubmodule()
   {
      String key;

      // Display welcome message and prompt for password
      password = Prompt.getText("\033[36m" + "Please enter your password: ");

      // Check if the password is correct
      if (User.login(email, password))
      {
         Prompt.showApplicationMessage("Successful login");
         System.out.println();

         // Get the user
         key = guestUser.getLoggedUserId();
         loggedUser = User.getUser(key);

         if (loggedUser != null)
         {
            System.out.println("****** Welcome " + loggedUser.getName());
         }

      } else
      {
         System.out.println("Invalid password");
      }

   }// loginSubmodule
   
   // Private method to handle user registration
   private void registerSubmodule()
   {
      // Declare variables
      int userTypeChoice;
      String type="", key = "", practice = "", dateText = "";
      Date date;
      User newUser = null;

      // Prompt for name, and new password and generate the hash of the password
      String name = Prompt.getText("Name: ");
      password = getInitialPassword();
      String passwordHash = Crypto.generateHash(password);

      // Prompt for user type and for the additional information (date of birth or practice)
      userTypeChoice = getChoice(new String[]{"Patient", "Doctor"});
      switch (userTypeChoice)
      {
         case 1 :
            type = "Patient";
            dateText = Prompt.getDateText("Please enter your date of birth (dd/MM/yyyy): ", "dd/MM/yyyy");
            date = Helper.dateFromString(dateText);
            newUser = new Patient(name, type, email, passwordHash, date);
            break;
         case 2:
            type = "Doctor";
            practice = Prompt.getText("Please enter your practice: ");
            newUser = new Doctor(name, type, email, passwordHash, practice);
            break;
      };

      // Register the user saving his data into the file
      try
      {
         // Call the registerUser method from the User class
         if (newUser != null && newUser.register())
         {
            Prompt.showApplicationMessage("User successfully registered!");

            // Set the new registered user as the logged user
            loggedUser = newUser;
            System.out.println("***** Welcome " + loggedUser + "\n*****");
         } else
         {
            System.out.println("Registration failed, please restart application and try again.");
         }
      } catch (Exception e)
      {
         Prompt.showApplicationMessage("Error creating new user: " + e.getMessage());
      }
   }// registerSubmodule
   
   // Method to handle doctor-specific functionalities
   public boolean doctorModule()
   {
      // Declare variables
      String patientEmail;
      int choice;

      if (loggedUser instanceof Doctor)
      {
         Doctor doctor = (Doctor) loggedUser;
         System.out.println("\nDetails:");
         System.out.println(doctor);
         System.out.println();

         if (visitingPatient == null)
         {
            patientEmail = Prompt.getText("Please enter the email of the patient: ");
            System.out.println();

            visitingPatient = new Patient();
            visitingPatient.setEmail(patientEmail);

            String patientKey = Data.getKeyByValue(Config.getUserFile(), patientEmail);

            if (patientKey == null)
            {
               Prompt.showApplicationMessage("Patient not found. The patient needs to be registered first.");
               visitingPatient = null;
               return true;
            } else {
               visitingPatient.setId(patientKey);
            }
         } else {
            System.out.println("Current patient email: " + visitingPatient.getEmail());
            System.out.println();

            choice = getChoice(new String[]{"Change patient", "Continue with the patient", "Exit"});
            switch (choice)
            {
               case 1 -> {
                  patientEmail = Prompt.getText("Please enter the email of the patient: ");
                  System.out.println();

                  visitingPatient = new Patient();
                  visitingPatient.setEmail(patientEmail);
                  visitingPatient.setId(Data.getKeyByValue(Config.getUserFile(), patientEmail));
               }
               case 3 -> {
                  return true;
               }
            }
         }

         return visitSubmodule();

      } else
      {
         System.out.println("\t\t\tNot a doctor");
         return false;
      }
   }// doctorModule
   
   // Method to handle patient-specific functionalities
   public boolean patientModule()
   {
      int choice;

      if (loggedUser instanceof Patient)
      {
         Patient patient = (Patient) loggedUser;
         System.out.println("\nDetails:");
         System.out.println(patient);

         choice = getChoice(new String[]{"View medical records", "Self-care recommendations", "Exit"});
         switch (choice)
         {
            case 1 -> viewRecordsSubmodule();
            case 2 -> selfCareSubmodule();
            case 3 -> {
               return true;
            }
         }
      } else
      {
         System.out.println("Not a patient");
      }

      return false;
   }// patientModule
   
   // Method to handle self-care recommendations
   public void selfCareSubmodule()
   {
      SurveyBot survey = new SurveyBot();
      survey.outputResults();
   }// selfCareSubmodule

   // Method to record the new metrics for a patient
   public void recordMetricsSubmodule()
   {
      Visit newVisit = new Visit(loggedUser.getId(), visitingPatient.getId());
      newVisit.registerMetrics();
   }

   // Method to view the records of a patient
   private void viewRecordsSubmodule()
   {

      if (loggedUser instanceof Patient)
      {
         visitingPatient = (Patient) loggedUser;
      }

      Visit newVisit = new Visit(loggedUser.getId(), visitingPatient.getId());
      newVisit.readMetrics(visitingPatient.getId());

   }//viewingPatientRecords
   
   // Method to display a list of options and get the user's choice
   private static int getChoice(String[] options)
   {
      int choice;

      System.out.println(COLOR_CYAN);
      for (int i = 0; i < options.length; i++)
      {
         System.out.println((i + 1) + ". " + options[i]);
      }
      choice = Prompt.getInt("Please choose an option: " + COLOR_RESET);
      System.out.println();

      if (choice < 1 || choice > options.length)
      {
         System.out.println("Invalid choice");
         return getChoice(options);
      }

      return choice;
   }// getChoice
   
   // Method to get the initial password from the user
   private static String getInitialPassword()
   {
      // Prompt the user to enter a password
      String password = Prompt.getText("Please enter your password: ");
      
      // Ensure the password is at least 6 characters long
      while (password.length() < 6)
      {
         System.out.println("Password must be at least 6 characters long");
         password = Prompt.getText("Please enter your password: ");
      }
      
      // Confirm the password by asking the user to re-enter it
      if (!password.equals(Prompt.getText("Please confirm your password: ")))
      {
         System.out.println("Passwords do not match");
         getInitialPassword();
      }

      return password;
   }
   // Method to check if a user is logged in
   public boolean isLogged()
   {
      return loggedUser != null;
   }

}//class
