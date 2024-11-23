package data;

import java.io.*;

/****
 ***** Created by Eduardo González Jaimes on 11/20/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class Read
{
   public static String ReadFromDisk(String path) throws IOException
   {
      InputStream inputStream = null;

      try
      {
         File file = new File(path);
         inputStream = new FileInputStream(file);

         return readFromInputStream(inputStream);
      } finally
      {
         if (inputStream != null)
         {
            try
            {
               inputStream.close();
            } catch (IOException e)
            {
               e.printStackTrace();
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
