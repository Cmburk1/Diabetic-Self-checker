package data;

import java.io.IOException;

/****
 ***** Created by Eduardo González Jaimes on 11/22/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class Data
{

   public static String getData(String path, String key)
   {
      String data = Read.ReadFromDisk(path);

      if (data.equals("Error"))
      {
         return "Error getting data";
      }

      for (String line : data.split("\n"))
      {
         if (line.contains(key))
         {
            return line.split(key + ":")[1].trim();
         }
      }

      return "Data not found";
   }

   public static String getKeyByValue(String path, String value)
   {
      String data = Read.ReadFromDisk(path);

      if (data.equals("Error"))
      {
         System.out.println("Error getting data");
         return null;
      }

      for (String line : data.split("\n"))
      {
         if (line.contains(value))
         {
            return line.split(":")[0].trim();
         }
      }

      System.out.println("Value not found");
      return null;
   }

   public static String getValue(String path, String key, int position)
   {
      String data = getData(path, key);

      if (data.equals("Error"))
      {
         return "Not found";
      }

      String[] values = data.split(",");

      if (values.length < position)
      {
         return "Not found";
      } else
      {
         return values[position];
      }

   }

}//class
