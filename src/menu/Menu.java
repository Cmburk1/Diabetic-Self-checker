/****
 ***** Created by Group 2 on 28/11/2024
 ***** Diabetes Application
 *****/

package menu;

import common.Crypto;
import common.Prompt;
import data.Config;
import data.Data;
import selfcare.Survey;
import user.Doctor;
import user.Patient;
import user.User;
import visit.Visit;

import java.util.Date;


public class Menu
{
   final private static String COLOR_CYAN = "\033[36m";
   final private static String COLOR_MAGENTA = "\033[35m";
   final private static String COLOR_RESET = "\033[0m";

   private static User loggedUser;
   private static Patient visitingPatient;
   private String email, password;

   public Menu()
   {
   }//menu

   public void printCurrentUserInfo()
   {
      System.out.println(loggedUser);
   }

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

   private void loginSubmodule()
   {
      // Display welcome message and prompt for password
      password = Prompt.getText("\033[36m" + "Please enter your password: ");

      // Check if the password is correct
      if (User.login(email, password))
      {
         Prompt.showApplicationMessage("Successful login");
         System.out.println();

         // Get the key for the user
         String key = Data.getKeyByValue(Config.getUserFile(), email);

         // Retrieve the full user data given the key and create an array splitting the data by commas
         String[] userData = Data.getDataArray(Config.getUserFile(), key);

         // Determine user type and create the appropriate object
         if (userData != null && userData.length >= 1 && userData[1].equalsIgnoreCase("doctor"))
         {
            // Set the logged user as a doctor
            loggedUser = new Doctor(
                    userData[0],  // name
                    userData[1],  // type
                    userData[2],  // email
                    userData[3],  // passwordHash
                    userData[4]   // practice
            );
         } else if (userData[1].equalsIgnoreCase("patient"))
         {
            // Set the logged user as a patient
            loggedUser = new Patient(
                    userData[0],  // name
                    userData[1],  // type
                    userData[2],  // email
                    userData[3],  // passwordHash
                    new Date(userData[4])  // birth date
            );
         } else
         {
            // Set the logged user to null if the user type is not recognized
            loggedUser = null;
         }

         if (loggedUser != null)
         {
            System.out.println("****** Welcome " + loggedUser.getName());
         }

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
            visitingPatient.setId(Data.getKeyByValue(Config.getUserFile(), patientEmail));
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

   public void selfCareSubmodule()
   {
      Survey survey = new Survey();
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

   private static String getInitialPassword()
   {
      String password = Prompt.getText("Please enter your password: ");

      while (password.length() < 6)
      {
         System.out.println("Password must be at least 6 characters long");
         password = Prompt.getText("Please enter your password: ");
      }

      if (!password.equals(Prompt.getText("Please confirm your password: ")))
      {
         System.out.println("Passwords do not match");
         getInitialPassword();
      }

      return password;
   }

   public boolean isLogged()
   {
      return loggedUser != null;
   }

}//class
