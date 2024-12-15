/****
 ***** Created by Eduardo González Jaimes on 27/11/24
 ***** Class to read data from a file.
 ***** Reference: https://www.w3schools.com/java/java_files_read.asp
 ****/

package data;

import common.Prompt;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Read
{
   /**
    * Method to read data from a file given its path.
    *
    * @param path The path of the file.
    * @return The content of the file, or null if an error occurred.
    */
   public static String readFromDisk(String path)
   {
      // Declare variable
      StringBuilder data = new StringBuilder();

      // Try to open the file for catching exceptions
      try
      {
         // Create a file object reading the file from the path
         File file = new File(path);

         // Create a scanner object to read the file
         Scanner reader = new Scanner(file);

         // Read the file line by line
         while (reader.hasNextLine())
         {
            // Append the line to the data
            data.append(reader.nextLine()).append("\n");
         }

         // Close the scanner
         reader.close();

         // Return the content of the file
         return data.toString();
      } catch (FileNotFoundException e) // Catch the exception
      {
         // As exception was caught, display the error message and return null
         Prompt.showApplicationMessage("Error reading file: " + e.getMessage());
         return null;
      }//try-catch
   }//readFromDisk
}//class
