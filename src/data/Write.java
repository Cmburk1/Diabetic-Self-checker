package data;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/****
 ***** Created by Eduardo González Jaimes on 11/27/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class Write
{
   public static boolean WriteToDisk(String path, String data)
   {
      try
      {
         File file = new File(path);
         try
         {
            FileWriter fileWriter = new FileWriter(file, true); // Set append to true
            fileWriter.write(data + System.lineSeparator()); // Add a new line
            fileWriter.close();
            return true;
         } catch (IOException e)
         {
            System.out.println("Error writing to file: " + e.getMessage());
            return false;
         }
      } catch (Exception e)
      {
         System.out.println("Error creating file: " + e.getMessage());
         return false;
      }
   }
}//class
