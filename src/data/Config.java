package data;

/****
 ***** Created by Eduardo González Jaimes on 12/8/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class Config
{
   private static final String DIRECTORY = "./data/";

   private static final String DATA_FILE = "data.txt";
   private static final String USER_FILE = "user.txt";
   private static final String VISIT_FILE = "visit.txt";
   private static final String TEST_FILE = "test.txt";

   public static String getDataFile()
   {
      return DIRECTORY + DATA_FILE;
   }

   public static String getUserFile()
   {
      return DIRECTORY + USER_FILE;
   }

   public static String getVisitFile()
   {
      return DIRECTORY + VISIT_FILE;
   }

   public static String getTestFile()
   {
      return DIRECTORY + TEST_FILE;
   }
}//class
