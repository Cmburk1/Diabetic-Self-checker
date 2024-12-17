/****
 ***** Created by Eduardo Gonzalez on 22/11/24
 ***** Class for read and write data from and to a file.
 *****/

package data;

import common.Prompt;

import java.io.File;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Data
{
   // Declare constants for splitting the data in the file
   public static final String SEPARATOR_OF_KEYS = ":", SEPARATOR_OF_VALUES = ";";

   /**
    * Get data as a whole String from a file given a key (identifier).
    * The data corresponds to a line of the text file.
    *
    * @param path The path of the file
    * @param key  The key (identifier) of the line
    * @return The whole line with that key or null if the data was not found
    */
   public static String getData(String path, String key)
   {
      // Get the data from the file
      String data = Read.readFromDisk(path);

      // Check if there was an error getting the data (received null from the method)
      if (data == null)
      {
         // Display error message and return null
         Prompt.showApplicationMessage("Error getting data");
         return null;
      }//if

      // Iterate over the lines of the file
      for (String line : data.split("\n"))
      {
         // Check if the line contains the given key
         if (line.contains(key))
         {
            // Return the line with the key
            return line.split(key + SEPARATOR_OF_KEYS)[1].trim();
         }//if
      }//for

      // Return null if the data was not found
      Prompt.showApplicationMessage("Data not found");
      return null;
   }//getData

   /**
    * Get data as a String array from a file given a key (identifier).
    * The data corresponds to a line of the text file, split for the defined separator string.
    *
    * @param path The path of the file
    * @param key  The key (identifier) of the line
    * @return The array of values or null if the data was not found
    */
   public static String[] getDataArray(String path, String key)
   {
      // Declare variable and assign the data from the file for the given key
      String data = getData(path, key);

      // Check if the data is null
      if (data != null)
      {
         // Return the data split by the defined separator
         return data.split(SEPARATOR_OF_VALUES);
      } else
      {
         // Return null if the data was not found
         return null;
      }//if-else
   }//getDataArray

   /**
    * Get a specific key given the path of the file and a value.
    * The data corresponds to the first line of the text file that contains the value.
    * In case of error, it will return null.
    *
    * @param path  The identifier of the file
    * @param value The value to search
    * @return The first line with the value or null if the data was not found
    */
   public static String getKeyByValue(String path, String value)
   {
      // Get the data from the file
      String data = Read.readFromDisk(path);

      // Check if there was an error getting the data (received null from the method)
      if (data == null)
      {
         // Display error message and return null
         Prompt.showApplicationMessage("Error getting data");
         return null;
      }//if

      // Iterate over the lines of the file
      for (String line : data.split("\n"))
      {
         // Check if the line contains the value
         if (line.contains(value))
         {
            // Return the key (identifier) of the line
            return line.split(SEPARATOR_OF_KEYS)[0].trim();
         }//if
      }//for

      // Return null if the value was not found
      Prompt.showApplicationMessage("Not found");
      return null;
   }//getKeyByValue

   /***
    * Get a specific value from a line given the key and the position of the value.
    * In case of error, it will return null.
    * @param key The key (identifier) of the line
    * @param position The position of the value in the line
    * @return The value of the line in the given position
    */
   public static String getValue(String path, String key, int position)
   {
      // Get the data from the file
      String data = getData(path, key);

      // Check if the data is null or there was an error getting it
      if (data == null)
      {
         // Display error message and return null
         Prompt.showApplicationMessage("Error getting data");
         return null;
      }//if

      // Split the values of the line based on the defined separator
      String[] values = data.split(SEPARATOR_OF_VALUES);

      // Check if the position is out of bounds
      if (values.length < position)
      {
         // Display error message and return null
         Prompt.showApplicationMessage("Not found");
         return null;
      } else
      {
         // Return the value in the given position
         return values[position];
      }//if-else
   }//getValue

   /**
    * Write a line of data to a file given the path of the file.
    *
    * @param path The path of the file
    * @param data The data to write
    * @return True if the data was written successfully, false otherwise
    */
   public static boolean writeData(String path, String data)
   {
      // Return the result of writing the data to the file
      return Write.writeToDisk(path, data);
   }//writeData

   protected static boolean deleteLine(String filePath, String startWord)
   {
      // Path to the input file
      Path path = Paths.get(filePath);

      // Temporary file to write modified content
      Path tempPath = Paths.get(filePath + ".tmp");

      try (BufferedReader reader = Files.newBufferedReader(path);
           BufferedWriter writer = Files.newBufferedWriter(tempPath))
      {

         String currentLine;
         boolean lineRemoved = false;

         while ((currentLine = reader.readLine()) != null)
         {
            // Trim the line and check if it starts with the specified word
            // Use trim() to handle potential leading whitespace
            if (!lineRemoved && currentLine.trim().startsWith(startWord))
            {
               // Skip writing this line (effectively removing it)
               lineRemoved = true;
            } else
            {
               // Write the line to the temporary file
               writer.write(currentLine);
               writer.newLine();
            }
         }
      } catch (Exception e)
      {
         System.out.println(e.getMessage());
         return false;
      }

      try
      {
         // Replace the original file with the temporary file
         Files.delete(path);
         Files.move(tempPath, path);
         return true;
      } catch (IOException e)
      {
         System.out.println(e.getMessage());
         return false;
      }
   }
}//class
