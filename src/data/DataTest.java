package data;

import java.io.IOException;

/****
 ***** Created by Eduardo González Jaimes on 11/22/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class DataTest
{
   public static void main(String[] args) throws IOException
   {
      // Find by key in data file
      String dataUrl = Data.getData("./data/data.txt", "url");
      System.out.println(dataUrl);

      String pdfId = Data.getData("./data/data.txt", "pdfIdentifierSurvey");
      System.out.println(pdfId);

      // Find by email in users file
      String janeMail = "janedoe1990@gmail.com";
      String janeUserKey = Data.getKeyByValue("./data/user.txt", janeMail);
      if (janeUserKey.equals("Error"))
      {
         System.out.println("The user with the mail " + janeMail + " was not found");
      } else
      {
         System.out.println("The user's key with the mail " + janeMail + " is: " + janeUserKey);
      }

      // Find a specific value in a register given the key and its position
      int position = 0; // Corresponding to the user's name in the users file
      String janeName = Data.getValue("./data/user.txt", janeUserKey, position);
      if (janeName.equals("Not found"))
      {
         System.out.println("The value with the key " + janeUserKey + " was not found");
      } else
      {
         System.out.println("The value (name) of the user with the key " + janeUserKey + " is: " + janeName);
      }
   }//main
}//class
