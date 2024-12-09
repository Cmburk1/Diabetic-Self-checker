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


   public final static String DATA_FILE = "data.txt", USER_FILE = "user.txt";
   public final static String VISIT_FILE = "visit.txt", TEST_FILE = "test.txt";

   // Declare variables
   private static String path;

   /**
    * Get data as a whole String from a file given a key (identifier).
    * The data corresponds to a line of the text file.
    * @param path The path of the file
    * @param key The key (identifier) of the line
    * @return The whole line with that key or null if the data was not found
    */
   public static String getData(String path, String key)
   {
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

   /**
    * Get data as a String array from a file given a key (identifier).
    * The data corresponds to a line of the text file, split for the defined separator string.
    * @param path The path of the file
    * @param key The key (identifier) of the line
    * @return The array of values or null if the data was not found
    */
   public static String[] getDataArray(String path, String key)
   {
      // Declare variable and assign the data from the file for the given key
      String data = getData(path, key);

      if (data != null)
      {
         return data.split(SEPARATOR_OF_VALUES);
      } else {
         return null;
      }
   }

   /**
    * Get an specific key given the path of the file and a value.
    * The data corresponds to the first line of the text file that contains the value.
    * @param path The identifier of the file
    * @param value The value to search
    * @return The first line with the value or null if the data was not found
    */
   public static String getKeyByValue(String path, String value)
   {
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
    * Get a specific value from a line given the key and the position of the value.
    * @param pathIdentifier The identifier of the file
    * @param key The key (identifier) of the line
    * @param position The position of the value in the line
    * @return The value of the line in the given position
    */
   public static String getValue(String path, String key, int position)
   {
      // Get the data from the file
      String data = getData(path, key);

      // Check if the data is null or there was an error getting it
      if (data == null || data.equals("Error"))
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

   /**
    * Write a line of data to a file given the path of the file.
    * @param path The path of the file
    * @param data The data to write
    * @return True if the data was written successfully, false otherwise
    */
   public static boolean writeData(String path, String data)
   {
      return Write.writeToDisk(path, data);
   }

}//class
