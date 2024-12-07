package data;

/****
 ***** Created by Eduardo González Jaimes on 11/22/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class Data
{
   // Declare constants
   private static final String SEPARATOR_OF_KEYS = ":", SEPARATOR_OF_VALUES = ";";
   final static String DATA_DIRECTORY = "./data/";
   final static String DATA_FILE = "data.txt", USER_FILE = "user.txt";
   final static String VISIT_FILE = "visit.txt", TEST_FILE = "test.txt";

   // Declare variables
   private static String path;

   /**
    * Get data from a file given a key (identifier).
    * The data corresponds to a line of the text file.
    * @param pathIdentifier The identifier of the file
    * @param key The key (identifier) of the line
    * @return The data of the line of null if the data was not found
    */
   public static String getData(int pathIdentifier, String key)
   {
      // Assign the path according to the pathIdentifier
      path = getPath(pathIdentifier);

      // Get the data from the file
      String data = Read.readFromDisk(path);

      // Check if there was an error getting the data
      if (data.equals("Error"))
      {
         System.out.println("Error getting data");
         return null;
      }

      // Iterate over the lines of the file
      for (String line : data.split("\n"))
      {
         if (line.contains(key))
         {
            return line.split(key + SEPARATOR_OF_KEYS)[1].trim();
         }
      }

      // Return null if the data was not found
      System.out.println("Data not found");
      return null;
   }

   public static String[] getDataArray(int pathIdentifier, String key)
   {
      // Declare variable and assign the data from the file for the given key
      String data = getData(pathIdentifier, key);

      if (data != null)
      {
         return getData(pathIdentifier, key).split(SEPARATOR_OF_VALUES);
      } else {
         return null;
      }
   }

   // Get the key (identifier) for the specific files
   // 1. User file
   // 2. Data file
   // 3. Visit file
   public static String getKeyByValue(int pathIdentifier, String value)
   {
      // Assign the path according to the pathIdentifier
      path = getPath(pathIdentifier);

      // Get the data from the file
      String data = Read.readFromDisk(path);

      // Check if there was an error getting the data
      if (data.equals("Error"))
      {
         System.out.println("Error getting data");
         return null;
      }

      // Iterate over the lines of the file
      for (String line : data.split("\n"))
      {
         // Check if the line contains the value
         if (line.contains(value))
         {
            // Return the key (identifier) of the line
            return line.split(SEPARATOR_OF_KEYS)[0].trim();
         }
      }

      // Return null if the value was not found
      System.out.println("Not found");
      return null;
   }

   /***
    * Get a specific value from a line given the key and the position of the value
    * @param pathIdentifier The identifier of the file
    * @param key The key (identifier) of the line
    * @param position The position of the value in the line
    * @return The value of the line in the given position
    */
   public static String getValue(int pathIdentifier, String key, int position)
   {
      // Get the data from the file
      String data = getData(pathIdentifier, key);

      // Check if there was an error getting the data
      if (data.equals("Error"))
      {
         System.out.println("Not found");
         return null;
      }

      // Split the values of the line
      String[] values = data.split(SEPARATOR_OF_VALUES);

      if (values.length < position)
      {
         return "Not found";
      } else
      {
         return values[position];
      }
   }

   private static String getPath(int pathIdentifier)
   {
      String path = DATA_DIRECTORY;

      path += switch (pathIdentifier)
      {
         case 1 -> USER_FILE;
         case 2 -> DATA_FILE;
         case 3 -> VISIT_FILE;
         case 4 -> TEST_FILE;
         default -> "";
      };

      return path;
   }

   public static boolean writeData(int pathIdentifier, String data)
   {
      path = getPath(pathIdentifier);
      return Write.writeToDisk(path, data);
   }

}//class
