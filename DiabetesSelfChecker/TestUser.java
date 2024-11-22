package DiabetesSelfChecker;

import java.util.Scanner;
import java.util.UUID;

/****
 ***** Created by pcurr on 15/11/2024
 ***** DiabetesHealthCheckerApplicatio
 *****/

public class TestUser {
   public static void main(String[] args) {

      Scanner keyboard = new Scanner(System.in);

      System.out.println("=================================================================================");
      System.out.println("                    WELCOME TO COM-809 DIABETES SELF-CHECKER                     ");
      System.out.println("=================================================================================");
      System.out.println();
      char usertype = Prompt.getChar("-Are you a Patient or Doctor? (Enter P for Patient or D for Doctor): ");

      String userName = Prompt.getText("-Please provide your name: ");

      //declareUser
      User user = null;
      String userID;

      //ifStatement to branch out between Patient and Doctor subclasses
      if(usertype == 'P' || usertype == 'p'){
         userID = UUID.randomUUID().toString();//generate random patientID
         System.out.println("Your Patient ID is: " + userID);
         user = new Patient(userName, userID);
      }
      else if(usertype == 'D' || usertype == 'd'){
        userID= Prompt.getText("-Please provide your Doctor ID: ");
         user = new Doctor(userName, userID);
      }
      else{
         System.out.println("Invalid selection.");
         usertype = Prompt.getChar("-Are you a Patient or Doctor? (Enter P for Patient or D for Doctor): ");
         return;
      }

      //Specific questions depending on above userType
      user.askMetrics();

      //Display data captured for user whether doctor or patient
      user.printMetrics();

      //Evaluate metrics collected in report format
      user.evaluateMetrics();

      //closeScanner
      keyboard.close();

   }//main
}//class
