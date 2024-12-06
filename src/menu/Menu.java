package menu;

import common.Crypto;
import common.Prompt;
import data.Data;
import user.Doctor;
import user.Patient;
import user.User;
import visit.Visit;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import static user.User.getUser;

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

   private static User userMenu;

   public Menu()
   {
      keyboard = new Scanner(System.in);
   }//menu

   public void userModule()
   {
      //declare variable
      char userModuleChoice;
      String email, password;

      System.out.println("Welcome to Diabetes Health Checker Application");
      System.out.println("----------------------------------");
      email = Prompt.getText("Please enter your email address: ");
      String key = Data.getKeyByValue("./data/user.txt", email);

      if (key != null)
      {
         userMenu = getUser(key);

         System.out.println("Welcome " + userMenu.getName());
         password = Prompt.getText("Please enter your password: ");
         if (userMenu.login(password))
         {
            System.out.println("Login successful");
         } else
         {
            System.out.println("Invalid password");
         }
      } else
      {
         userModuleChoice = Prompt.getChar("User not registered. Do you want to register? (Y/N)");
         if (userModuleChoice == 'Y')
         {
            // NEW REGISTRATION
            System.out.println("Please register ");
            System.out.println("----------------");
            password = Prompt.getText("Please select password (6 alphanumeric chars) : ");
            String passwordHash = Crypto.generateHash(password);
            String type = Prompt.getText("Are you Doctor or Patient? (Patient/ Doctor): ");

            // Create new user
            User user = null;

            String additionalInfo = "";
            if (type.equalsIgnoreCase("PATIENT"))
            {
               String name = Prompt.getText("Please confirm patient name: ");
               String birthDateString = Prompt.getText("Please enter your date of birth (dd/MM/yyyy): ");

               // parse
               Date birthDate = null;

               try
               {
                  birthDate = new SimpleDateFormat("dd/MM/yyyy").parse(birthDateString);
                  additionalInfo = birthDateString;
               } catch (Exception e)
               {
                  System.out.println("Invalid date format, please try again.");
                  System.exit(1);
               }

               user = new Patient(name, "Patient", email, passwordHash, birthDate);

            } else if (type.equalsIgnoreCase("DOCTOR"))
            {
               String name = Prompt.getText("Please confirm your practicing GP name: ");
               String practice = Prompt.getText("Please enter your practice: ");
               additionalInfo = practice;

               user = new Doctor(name, "Doctor", email, passwordHash, practice);
            } else
            {
               System.out.println("Invalid user type. Please try again.");
               System.exit(1);
            }

            // Register new user
            user.register(additionalInfo);
         } else
         {
            System.out.println("You have chosen not to register. Exiting the application");
         }
      }

   }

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
      System.out.println(userMenu);
   }

   public void printCurrentUserType()
   {
      System.out.println("User type: " + userMenu.getType());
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
      newVisit.registerMetrics(userMenu.getId());
      newVisit.printMetrics();
   }

}//class
