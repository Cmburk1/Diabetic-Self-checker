/****
 ***** Created by Ciaran Burke on 28/11/2024
 ***** Diabetes Application Menu - interface to navigate and manage user information.
 ***** It handles user login, registration and various modules for both doctors and patients.
 ***** This class uses various helper classes and methods for input prompts, data handling,
 ***** and cryptographic operations.
 *****/

package menu;

import common.*;
import data.*;
import selfcare.SurveyBot;
import user.*;
import visit.Visit;

import java.util.Date;

public class Menu
{
   // Declare colour constants for console output
   final private static String COLOR_CYAN = "\033[36m";
   final private static String COLOR_RESET = "\033[0m";
   final private static String COLOR_BLUE = "\033[34m";

   // Declare user-related variables
   private static User loggedUser, guestUser;
   private static Patient visitingPatient;
   private String email, password;

   // Constructor
   public Menu()
   {
   }//menu

   /**
    * Method to display the information of the current logged user
    */
   public void printCurrentUserInfo()
   {
      // Print the information of the current logged user
      System.out.println(loggedUser);
   }

   /**
    * Method to get the type (Doctor or Patient) of the logged user
    *
    * @return - the logged user
    */
   public String getLoggedUserType()
   {
      // Return the type of the logged user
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

      // Return false to continue
      return false;
   }

   /**
    * Method to show the header of the application
    */
   public void showHeader()
   {
      // Declare variable
      String title = COLOR_BLUE + """
              ######                                                   #                 
              #     # #   ##   #####  ###### ##### ######  ####       # #   #####  ##### 
              #     # #  #  #  #    # #        #   #      #          #   #  #    # #    #
              #     # # #    # #####  #####    #   #####   ####     #     # #    # #    #
              #     # # ###### #    # #        #   #           #    ####### #####  ##### 
              #     # # #    # #    # #        #   #      #    #    #     # #      #     
              ######  # #    # #####  ######   #   ######  ####     #     # #      #     
              """ + COLOR_RESET;

      // Print the title
      System.out.println(title);
   }

   /**
    * Method to show the main menu of the application
    *
    * @return - false to continue the application, true to exit
    */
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
            // If user not found, display message
            Prompt.showApplicationMessage("User not found");
         } else
         {
            // Call the loginSubmodule private method for processing the login
            loginSubmodule();
         }
      }
      // If user not found, offer registration or retry login
      else
      {
         // Choose between register, try login again or exit
         userModuleChoice = getChoice(new String[]{"Register", "Try login again", "Exit"});

         // Check the choice and call the corresponding method
         switch (userModuleChoice)
         {
            case 1 -> registerSubmodule();
            case 2 -> userModule();
            case 3 ->
            {
               return true;
            }
         }//switch
      }//if-else

      // Return false to continue
      return false;
   }//userModule

   /**
    * Method to handle user login
    */
   private void loginSubmodule()
   {
      // Declare variable
      String key;

      // Display welcome message and prompt for password
      password = Prompt.getText("\033[36m" + "Please enter your password: ");

      // Check if the password is correct
      if (User.login(email, password))
      {
         // Display successful login message
         Prompt.showApplicationMessage("Successful login");
         System.out.println();

         // Get the user and set it as the logged user
         key = guestUser.getLoggedUserId();
         loggedUser = User.getUser(key);

         // Display the welcome message, checking if the user is not null
         if (loggedUser != null)
         {
            System.out.println("****** Welcome " + loggedUser.getName());
         }
      } else
      {
         // Display invalid password message
         Prompt.showApplicationMessage("Invalid password");
      }
   }//loginSubmodule

   /**
    * Method to handle user registration
    */
   private void registerSubmodule()
   {
      // Declare variables
      int userTypeChoice;
      String type = "", practice = "", dateText = "";
      Date date;
      User newUser = null;

      // Prompt for name, and new password and generate the hash of the password
      String name = Prompt.getText("Name: ");
      password = getInitialPassword();
      String passwordHash = Crypto.generateHash(password);

      // Prompt for user type and for the additional information (date of birth or practice)
      userTypeChoice = getChoice(new String[]{"Patient", "Doctor"});

      // Check the choice and create the user object depending on the type
      switch (userTypeChoice)
      {
         case 1:
            type = "Patient";

            // Prompt for the date of birth (specific data of the patient) and create the user object
            dateText = Prompt.getDateText("Please enter your date of birth (dd/MM/yyyy): ", "dd/MM/yyyy");
            date = Helper.dateFromString(dateText);
            newUser = new Patient(name, type, email, passwordHash, date);
            break;
         case 2:
            type = "Doctor";

            // Prompt for the practice (specific data of the doctor) and create the user object
            practice = Prompt.getText("Please enter your practice: ");
            newUser = new Doctor(name, type, email, passwordHash, practice);
            break;
      }//switch

      // If the user is not null and the registration is successful
      if (newUser != null && newUser.register())
      {
         // Display successful registration message
         Prompt.showApplicationMessage("User successfully registered!");

         // Set the new registered user as the logged user
         loggedUser = newUser;
         Prompt.showApplicationMessage("*** Welcome " + loggedUser.getName() + " ***");
      } else
      {
         // Display failed registration message
         Prompt.showApplicationMessage("Registration failed, please restart application and try again.");
      }//if-else
   }//registerSubmodule

   /**
    * Method to handle doctor-specific functionalities
    *
    * @return - false to continue the application, true to exit
    */
   public boolean doctorModule()
   {
      // Declare variables
      String patientEmail;
      int choice;

      // Check if the logged user is a doctor
      if (loggedUser instanceof Doctor)
      {
         // Cast the logged user to a doctor
         Doctor doctor = (Doctor) loggedUser;

         // Display the details of the doctor
         System.out.println("\nDetails:");
         System.out.println(doctor);
         System.out.println();

         // Check if the visiting patient is null
         if (visitingPatient == null)
         {
            // Prompt for the email of the patient
            patientEmail = Prompt.getText("Please enter the email of the patient: ");
            System.out.println();

            // Create a new patient object and set the email
            visitingPatient = new Patient();
            visitingPatient.setEmail(patientEmail);

            // Get the key of the patient from the data file
            String patientKey = Data.getKeyByValue(Config.getUserFile(), patientEmail);

            // Check if the patient is not found
            if (patientKey == null)
            {
               // Display message and set the visiting patient to null
               Prompt.showApplicationMessage("Patient not found. The patient needs to be registered first.");
               visitingPatient = null;
               return true;
            } else
            {
               // Set the id of the patient
               visitingPatient.setId(patientKey);
            }//if-else
         } else
         {
            // Display the current patient email
            System.out.println("Current patient email: " + visitingPatient.getEmail());
            System.out.println();

            // Show the options for the visit module
            choice = getChoice(new String[]{"Change patient", "Continue with the patient", "Exit"});

            // Check the choice and call the corresponding method
            switch (choice)
            {
               // Change the patient
               case 1 ->
               {
                  patientEmail = Prompt.getText("Please enter the email of the patient: ");
                  System.out.println();

                  visitingPatient = new Patient();
                  visitingPatient.setEmail(patientEmail);
                  visitingPatient.setId(Data.getKeyByValue(Config.getUserFile(), patientEmail));
               }
               // Continue with the patient is passed
               // Exit
               case 3 ->
               {
                  return true;
               }
            }
         }

         // Call the visitSubmodule method to process the visit
         return visitSubmodule();

      } else
      {
         // Display message and return false
         Prompt.showApplicationMessage("Not a doctor");
         return false;
      }//if-else
   }//doctorModule

   /**
    * Method to handle patient-specific functionalities
    *
    * @return - false to continue the application, true to exit
    */
   public boolean patientModule()
   {
      // Declare variable
      int choice;

      // Check if the logged user is a patient
      if (loggedUser instanceof Patient)
      {
         // Cast the logged user to a patient
         Patient patient = (Patient) loggedUser;

         // Display the details of the patient
         System.out.println("\nDetails:");
         System.out.println(patient);

         // Show the options for the patient module
         choice = getChoice(new String[]{"View medical records", "Self-care recommendations", "Exit"});

         // Check the choice and call the corresponding method
         switch (choice)
         {
            case 1 -> viewRecordsSubmodule();
            case 2 -> selfCareSubmodule();
            case 3 ->
            {
               return true;
            }
         }
      } else
      {
         // Display error message
         Prompt.showApplicationMessage("Not a patient");
      }//if-else

      // Return false to continue
      return false;
   }//patientModule

   /**
    * Method to handle self-care recommendations.
    * This recommendation is based on the answers to a survey, and it is generated by the bot.
    */
   public void selfCareSubmodule()
   {
      // Create a new instance of the SurveyBot class and output the results
      SurveyBot survey = new SurveyBot();
      survey.outputResults();
   }//selfCareSubmodule

   /**
    * Method to record the new metrics for a patient
    */
   public void recordMetricsSubmodule()
   {
      // Create a new visit object passing the logged user Id and the visiting patient Id
      Visit newVisit = new Visit(loggedUser.getId(), visitingPatient.getId());

      // Register the metrics
      newVisit.registerMetrics();
   }//recordMetricsSubmodule

   /**
    * Method to view the records of a patient
    */
   private void viewRecordsSubmodule()
   {
      // Check if the logged user is a patient
      if (loggedUser instanceof Patient)
      {
         // Cast the logged user to a patient
         visitingPatient = (Patient) loggedUser;
      }

      // Create a new visit object passing the logged user Id and the visiting patient Id
      Visit newVisit = new Visit(loggedUser.getId(), visitingPatient.getId());
      newVisit.readMetrics(visitingPatient.getId());

   }//viewingPatientRecords

   // Method to display a list of options and get the user's choice
   private static int getChoice(String[] options)
   {
      // Declare variable
      int choice;

      // Display the options iterating through the array
      System.out.println(COLOR_CYAN);
      for (int i = 0; i < options.length; i++)
      {
         System.out.println((i + 1) + ". " + options[i]);
      }
      choice = Prompt.getInt("Please choose an option: " + COLOR_RESET);
      System.out.println();

      // Check if the choice is invalid checking if it is less than 1 or greater than the length of the array
      if (choice < 1 || choice > options.length)
      {
         // Display message and call the method recursively for trying again
         Prompt.showApplicationMessage("Invalid choice");
         return getChoice(options);
      }//if

      // Return the choice of the user
      return choice;
   }//getChoice

   /**
    * Method to get the initial password from the user
    *
    * @return - the password entered by the user
    */
   private static String getInitialPassword()
   {
      final int MIN_PASSWORD_LENGTH = 6;

      // Prompt the user to enter a password
      String password = Prompt.getText("Please enter your password: ");

      // Ensure the password is at least 6 characters long (small validation)
      while (password.length() < MIN_PASSWORD_LENGTH)
      {
         // Display message and prompt the user to enter the password again
         Prompt.showApplicationMessage("Password must be at least " + MIN_PASSWORD_LENGTH + " characters long");

         // Prompt the user to enter the password again
         password = Prompt.getText("Please enter your password: ");
      }

      // Confirm the password by asking the user to re-enter it
      if (!password.equals(Prompt.getText("Please confirm your password: ")))
      {
         // Display message and call the method recursively for trying again
         System.out.println("Passwords do not match");
         getInitialPassword();
      }//if

      // Return the password
      return password;
   }

   /**
    * Method to check if a user is logged in
    *
    * @return - true if the user is logged, false otherwise
    */
   public boolean isLogged()
   {
      // Return true if the logged user is not null
      return loggedUser != null;
   }//isLogged
}//class
