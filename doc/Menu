package menu;

import java.util.Scanner;

/****
 ***** Created by Ciaran on 28/11/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class Menu {

   private Scanner keyboard;
   private String patientId = "text";
   private int doctorId = 0;
   private int specialistId = 0;

   public Menu() {
      keyboard = new Scanner(System.in);
   }//menu

   public void displayMenu() {

      //declare variable
      int choice;
      //show options
      do {
         System.out.println("\n1. Patient Login");
         System.out.println("2. Doctor Login");
         System.out.println("3. Consultant Login");
         System.out.println("4. Register as new patient");
         System.out.println("5. Continue as guest");
         System.out.println("6. Exit");
         //prompt user for choice
         System.out.println("\nPlease choose an option: ");
         //read choice
         choice = keyboard.nextInt();
         keyboard.nextLine();
         //show algorithm
         switch (choice) {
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
               System.out.println("You have chosen to exit the application");
            default:
               System.out.println("\nInvalid choice");
         }//switch
      } while (choice != 6);

      keyboard.close();

   }
   private void patientLogin() {
      System.out.println("\nPlease enter your Patient number: ");
      patientId = keyboard.nextLine();
      System.out.println("Patient ID entered: " + patientId);
      // Further processing for patient login
   }//patientLogin

   private void doctorLogin() {
      System.out.println("Please enter your doctor's ID: ");
      doctorId = keyboard.nextInt();
      keyboard.nextLine();
      System.out.println("Doctor ID entered: " + doctorId);
      // Further processing for doctor login
   }//doctorLogin

   private void consultantLogin() {
      System.out.println("Please enter your Specialist ID: ");
      specialistId = keyboard.nextInt();
      keyboard.nextLine();
      System.out.println("Specialist ID entered: " + specialistId);
      // Further processing for consultant login
   }//consultantLogin

   private void registerPatient() {
      System.out.println("You have chosen to register");
      // Further processing for patient registration
   }//registerPatient

   private void continueAsGuest() {
      System.out.println("Continue as guest");
      // Further processing for guest access
   }//continueAsGuest

   public static void main(String[] args) {
      Menu menu = new Menu();
      menu.displayMenu();
   }//main


}//class
