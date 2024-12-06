package visit;

import bot.Bot;
import data.Data;
import selfcare.Survey;

import java.io.IOException;
import java.util.Scanner;

/****
 ***** Created by pcurr on 15/11/2024
 ***** DiabetesHealthCheckerApplication
 *****/

public class VisitTest
{
   public static void main(String[] args) throws IOException
   {

      Scanner keyboard = new Scanner(System.in);

      //test values assuming already logged in at this point
      long testPatientId = 31276372;
      long testDoctorId = 972381727;

      System.out.println("=================================================================================");
      System.out.println("                    WELCOME TO COM-809 DIABETES CHECKER VISIT                    ");
      System.out.println("=================================================================================");
      System.out.println();

      //create visit
      Visit testVisit = new Visit();

      //run visit
      testVisit.visit(testPatientId, testDoctorId);

      //closeScanner
      keyboard.close();

   }//main
}//class
