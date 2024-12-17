/****
 ***** Created by Eduardo González Jaimes on 27/11/24
 ***** Class to write data to a file.
 ***** Reference: https://www.w3schools.com/java/java_files_create.asp
 ****/

package data;

import common.Prompt;

import java.io.File;
import java.io.FileWriter;

import static data.Data.deleteLine;

public class Write
{
   /***
    * Method to write data to a file given its path, and the data to write.
    * @param path The path of the file.
    * @param data The data to write.
    * @return True if the data was written successfully, false otherwise.
    */
   public static boolean writeToDisk(String path, String data)
   {
      try
      {
         // Create a file object reading the file from the path
         File file = new File(path);

         // Create a file writer object
         FileWriter fileWriter = new FileWriter(file, true);

         // Write the data to the file adding a new line
         fileWriter.write(data + System.lineSeparator());

         // Close the file writer
         fileWriter.close();

         // As the data was written successfully, return true
         return true;
      }
      // Catch the exception
      catch (Exception e)
      {
         // Display the error message and return false
         Prompt.showApplicationMessage("Error creating file: " + e.getMessage());
         return false;
      }//try-catch
   }//writeToDisk

   public static boolean replaceLine(String path, String oldLine, String newLine){
      boolean result = deleteLine(path, oldLine);

      if (result){
         return writeToDisk(path, newLine);
      } else {
         return false;
      }
   }
}//class
