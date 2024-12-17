/****
 ***** Created by Eduardo González Jaimes on 28/11/24
 ***** Class to test the Write class.
 ****/

package data;

import static data.Write.replaceLine;

public class WriteTest
{
   public static void main(String[] args)
   {
      // Declare variables
      String path = "./data/test.txt";
      String data = "Hello, World!";

      // Write the data to the Test file
      replaceLine(path, "Hello, World!", "Hello, World! 2");
   }//main
}//class
