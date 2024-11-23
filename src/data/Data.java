package data;

import java.io.IOException;

/****
 ***** Created by Eduardo González Jaimes on 11/22/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class Data
{
   public static String getData(String path, String dataName) throws IOException
   {
      String data = Read.ReadFromDisk(path);

      for (String line : data.split("\n"))
      {
         if (line.contains(dataName))
         {
            return line.split(dataName + ":")[1].trim();
         }
      }

      return "Data not found";
   }

}//class
