/****
 ***** Created by Eduardo González Jaimes on 08/12/24
 ***** Test class for the Config class.
 ****/

package data;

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
