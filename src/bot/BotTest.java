package bot;

import data.Data;

import java.io.IOException;

/****
 ***** Created by Eduardo González Jaimes on 11/18/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class BotTest
{
   public static void main(String[] args) throws IOException
   {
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
      System.out.println(pdfIdentifier);

      Bot chat = new Bot(pdfIdentifier, prompt);

      System.out.println(chat.getResponse());

   }//main
}//class
