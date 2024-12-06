package common;

/****
 ***** Created by Eduardo González Jaimes on 12/6/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class PromptTest
{
   public static void main(String[] args)
   {
      // Get Datetime as text
      String datetime = Prompt.getDateText("Enter a date and time (dd/MM/YYYY): ","dd/MM/yyyy");
      System.out.println(datetime);
   }//main
}//class
