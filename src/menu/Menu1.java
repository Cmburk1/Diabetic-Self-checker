package menu;

import common.Prompt;
import user.Doctor;
import user.Patient;

import java.util.Date;
import java.util.Scanner;

/****
 ***** Created by Eduardo González Jaimes on 11/25/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class Menu1
{
   public Menu1()
   {
   }

   public static void main(String[] args)
   {
      Scanner keyboard = new Scanner(System.in);

      System.out.println("=================================================================================");
      System.out.println("                    WELCOME TO COM-809 DIABETES SELF-CHECKER                     ");
      System.out.println("=================================================================================");
      System.out.println();
      char usertype = Prompt.getChar("-Are you a Patient or Doctor? (Enter P for Patient or D for Doctor): ");

      String name = Prompt.getText("-Please provide your name: ");

      //declareUser
      String userID;

      //ifStatement to branch out between Patient and Doctor subclasses
      if (usertype == 'P' || usertype == 'p')
      {

         Date birthDate = Prompt.getDate("-Please provide your birthdate (dd/MM/yyyy): ", "dd/MM/yyyy");
         Patient patient = new Patient("Patient", name, birthDate);
         System.out.println("Your Patient ID is: " + patient.getId());
      } else if (usertype == 'D' || usertype == 'd')
      {
         String practice = Prompt.getText("-Please provide your practice: ");
         Doctor doctor = new Doctor("Doctor", name, practice);
         System.out.println("Your Doctor ID is: " + doctor.getId());
      } else
      {
         System.out.println("Invalid selection.");
         usertype = Prompt.getChar("-Are you a Patient or Doctor? (Enter P for Patient or D for Doctor): ");
         return;
      }

      //closeScanner
      keyboard.close();
   }//main
}//class
