/****
 ***** Created by Eduardo González Jaimes on 20/11/24
 ***** Class to test the Read class.
 ****/

package data;

public class ReadTest
{
   public static void main(String[] args)
   {
      // Read the data from the Data file
      System.out.println(Read.readFromDisk("data/data.txt"));

      // Read the data from the Test file
      System.out.println(Read.readFromDisk("data/test.txt"));
   }//main
}//class
