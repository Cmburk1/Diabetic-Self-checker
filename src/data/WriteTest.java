package data;

/****
 ***** Created by Eduardo González Jaimes on 11/28/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class WriteTest
{
   public static void main(String[] args)
   {
      String path = "./data/test.txt";
      String data = "Hello, World!";
      Write.writeToDisk(path, data);
   }//main
}//class
