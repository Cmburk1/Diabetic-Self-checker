package visit;

import bot.Bot;
import data.Data;
import selfcare.Survey;

import java.io.IOException;
import java.util.Scanner;

/****
 ***** Created by pcurr on 15/11/2024
 ***** DiabetesHealthCheckerApplicatio
 *****/

public class VisitTest
{
   public static void main(String[] args) throws IOException
   {

      Scanner keyboard = new Scanner(System.in);

      System.out.println("=================================================================================");
      System.out.println("                    WELCOME TO COM-809 DIABETES CHECKER VISIT                    ");
      System.out.println("=================================================================================");
      System.out.println();

      Visit newVisit = new Visit();

      //Specific questions depending on above userType
      newVisit.askMetrics();

      //Display data captured for user whether doctor or patient
      newVisit.printMetrics();

      //Evaluate metrics collected in report format
      System.out.println(Evaluate.evaluateMetrics(newVisit));

      //closeScanner
      keyboard.close();

   }//main
}//class
