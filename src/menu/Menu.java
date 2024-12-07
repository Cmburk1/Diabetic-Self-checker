package menu;

import common.Crypto;
import common.Prompt;
import data.Data;
import selfcare.Survey;
import selfcare.SurveyBot;
import user.Doctor;
import user.Patient;
import user.User;
import visit.Visit;

import java.util.Date;
import java.util.Scanner;

/****
 ***** Created by Ciaran on 28/11/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class Menu
{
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
   public void visitSubmodule()
   {
      // Declare variable
      int registerModuleChoice;

      // Show the options for the visit module
      registerModuleChoice = getChoice(new String[]{"Create a new record", "View patient records", "Return"});

      // Check the choice and call the corresponding method
      switch (registerModuleChoice)
      {
         case 1 -> recordMetricsSubmodule();
         case 2 -> viewRecordsSubmodule();
         case 3 -> showHeader(); // Return to the main menu
      }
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
      String key = Data.getKeyByValue(1, email);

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

         // Get the key for the user
         String key = Data.getKeyByValue(1, email);

         // Retrieve the full user data given the key and create an array splitting the data by commas
         String[] userData = Data.getData(1, key).split(",");

         // Determine user type and create the appropriate object
         if (userData[1].equalsIgnoreCase("doctor"))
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
            System.out.println("Welcome " + loggedUser.getName());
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

   public void doctorModule()
   {
      // Declare variables
      int choice;
      String patientEmail;

      if (loggedUser instanceof Doctor)
      {
         Doctor doctor = (Doctor) loggedUser;
         System.out.println("Doctor information:");
         System.out.println("Name: " + doctor.getName());
         System.out.println("Practice: " + doctor.getPractice());

         patientEmail = Prompt.getText("Please enter the email of the patient");
         visitingPatient = (Patient) User.getUser(Data.getKeyByValue(1, patientEmail));

         visitSubmodule();

      } else
      {
         System.out.println("Not a doctor");
      }
   }// doctorModule

   public void patientModule()
   {
      int choice;

      if (loggedUser instanceof Patient)
      {
         Patient patient = (Patient) loggedUser;
         System.out.println("Patient information:");
         System.out.println("Name: " + patient.getName());
         System.out.println("Birth Date: " + patient.getBirthDate());

         choice = getChoice(new String[]{"View medical records", "Self-care recommendations", "Return"});

         switch (choice)
         {
            case 1 -> viewRecordsSubmodule();
            case 2 -> selfCareSubmodule();
            case 3 -> showHeader();
         }
      } else
      {
         System.out.println("Not a patient");
      }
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
      System.out.println("Viewing patient records....");
   }//viewingPatientRecords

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
