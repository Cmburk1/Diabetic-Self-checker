package data;

/****
 ***** Created by Eduardo González Jaimes on 12/8/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class ConfigTest
{
   public static void main(String[] args)
   {
      // Get the paths of the files
      System.out.println(Config.getDataFile());
      System.out.println(Config.getUserFile());
      System.out.println(Config.getVisitFile());
      System.out.println(Config.getTestFile());
   }//main
}//class
