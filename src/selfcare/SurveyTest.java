package selfcare;

import bot.Bot;
import data.Data;

/****
 ***** Created by Eduardo González Jaimes on 11/29/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class SurveyTest
{
   public static void main(String[] args)
   {
      Survey survey = new Survey();

      String prompt = survey.CreatePrompt();

      String pdfIdentifier = Data.getData("./data/data.txt", "pdfIdentifierSurvey");

      Bot chat = new Bot(pdfIdentifier, prompt);

      System.out.println(chat.getResponse());
   }//main
}//class
