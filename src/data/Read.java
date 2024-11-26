package data;

import java.io.*;

/****
 ***** Created by Eduardo González Jaimes on 11/20/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class Read
{
   public static String ReadFromDisk(String path)
   {
      InputStream inputStream = null;

      try
      {
         File file = new File(path);
         try
         {
            inputStream = new FileInputStream(file);
         } catch (FileNotFoundException e)
         {
            System.out.println("File not found: " + e.getMessage());
            return "Error";
         }

         try
         {
            return readFromInputStream(inputStream);
         } catch (IOException e)
         {
            System.out.println("Error reading file: " + e.getMessage());
            return "Error";
         }
      } finally
      {
         if (inputStream != null)
         {
            try
            {
               inputStream.close();
            } catch (IOException e)
            {
               System.out.println("Error closing file: " + e.getMessage());
            }
         }
      }
   }

   private static String readFromInputStream(InputStream inputStream) throws IOException
   {
      StringBuilder resultStringBuilder = new StringBuilder();
      try (BufferedReader br = new BufferedReader(new InputStreamReader(inputStream)))
      {
         String line;
         while ((line = br.readLine()) != null)
         {
            resultStringBuilder.append(line).append("\n");
         }
      }
      return resultStringBuilder.toString();
   }
}//class
