package data;

/****
 ***** Created by Eduardo González Jaimes on 11/20/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class ReadTest
{
   public static void main(String[] args)
   {
      try
      {
         System.out.println(Read.ReadFromDisk("data/data.txt"));
      } catch (Exception e)
      {
         e.printStackTrace();
      }
   }//main
}//class
