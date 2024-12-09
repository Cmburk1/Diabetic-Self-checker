package selfcare;

import bot.Bot;
import data.Config;
import data.Data;

/****
 ***** Created by Eduardo González Jaimes on 11/29/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class SurveyBotTest
{
   public static void main(String[] args)
   {
      SurveyBot surveyBot = new SurveyBot();

      String prompt = surveyBot.CreatePrompt();

      String pdfIdentifier = Data.getData(Config.getDataFile(), "pdfIdentifierSurvey");

      Bot chat = new Bot(pdfIdentifier, prompt);

      System.out.println(chat.getResponse());
   }//main
}//class
