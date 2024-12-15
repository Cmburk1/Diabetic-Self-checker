/****
 ***** Created by Eduardo González Jaimes on 08/12/24
 ***** Configuration class that contains the paths of the data files.
 ****/

package data;

public class Config
{
   // Declare variables
   private static final String DIRECTORY = "./data/";
   private static final String DATA_FILE = "data.txt";
   private static final String USER_FILE = "user.txt";
   private static final String VISIT_FILE = "visit.txt";
   private static final String TEST_FILE = "test.txt";

   /**
    * Method to get the path of the data file
    *
    * @return the path of the data file
    */
   public static String getDataFile()
   {
      return DIRECTORY + DATA_FILE;
   }//getDataFile

   /**
    * Method to get the path of the user file
    *
    * @return the path of the user file
    */
   public static String getUserFile()
   {
      return DIRECTORY + USER_FILE;
   }//getUserFile

   /**
    * Method to get the path of the visit file
    *
    * @return the path of the visit file
    */
   public static String getVisitFile()
   {
      return DIRECTORY + VISIT_FILE;
   }//getVisitFile

   /**
    * Method to get the path of the test file (for testing purposes)
    *
    * @return the path of the test file
    */
   public static String getTestFile()
   {
      return DIRECTORY + TEST_FILE;
   }//getTestFile
}//class
