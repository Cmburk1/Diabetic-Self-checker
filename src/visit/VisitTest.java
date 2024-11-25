package visit;

import bot.Bot;
import common.Prompt;
import data.Data;
import user.Doctor;
import user.Patient;
import user.User;

import java.io.IOException;
import java.util.Scanner;
import java.util.UUID;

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
      System.out.println("                    WELCOME TO COM-809 DIABETES SELF-CHECKER                     ");
      System.out.println("=================================================================================");
      System.out.println();

      Visit newVisit = new Visit();

      //Specific questions depending on above userType
      newVisit.askMetrics();

      //Display data captured for user whether doctor or patient
      newVisit.printMetrics();

      //Evaluate metrics collected in report format
      System.out.println(Evaluate.evaluateMetrics(newVisit));

      String data = """
              Age Group: 18-24
              Gender: Male
              Ethnicity: Mixed
              Socioeconomic Status: 3
              BMI: Overweight
              Recent HbA1c Level: 7.5
              """;

      String prompt = "Based in the given document and this data, give some recommendations to the user. " +
              "Please don't mention about 'the paper', change references for the document title";

      String pdfIdentifier = Data.getData("./data/data.txt", "pdfIdentifier");

      Bot chat = new Bot(pdfIdentifier, prompt);

      System.out.println(chat.getResponse());

      //closeScanner
      keyboard.close();

   }//main
}//class
