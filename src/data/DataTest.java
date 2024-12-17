/****
 ***** Created by Eduardo González Jaimes on 22/11/24
 ***** Test class for the Data class.
 ****/

package data;

public class DataTest
{
   public static void main(String[] args)
   {
      // Declare variables
      final int NAME_POSITION_IN_USER_FILE = 0;
      String testDataKey = "url", testUserKey = "97238177";
      String testEmail = "john.smith@ulster.com";
      String testData = "Hello World!";
      String testDataToDelete = "expirationDate";
      boolean success;

//      // Find by key in data file
//      String dataValue = Data.getData(Config.getDataFile(), testDataKey);
//      System.out.println("Value for key " + testDataKey + " in data file:\n" + dataValue);
//      System.out.println();
//
//      // Find by key in user file
//      String userValue = Data.getData(Config.getUserFile(), testUserKey);
//      System.out.println("Value for key " + testUserKey + " in user file:\n" + userValue);
//      System.out.println();
//
//      // Find by email in users file
//      testUserKey = Data.getKeyByValue(Config.getUserFile(), testEmail);
//      if (testUserKey == null)
//      {
//         System.out.println("The user with the mail " + testEmail + " was not found");
//      } else
//      {
//         System.out.println("The user's key with the mail " + testEmail + " is: " + testUserKey);
//      }//if-else
//      System.out.println();
//
//      // Find a specific value in a register given the key and its position
//      String janeName = Data.getValue(Config.getUserFile(), testUserKey, NAME_POSITION_IN_USER_FILE);
//      if (janeName != null && janeName.equals("Not found"))
//      {
//         System.out.println("The value with the key " + testUserKey + " was not found");
//      } else
//      {
//         System.out.println("The value (name) of the user with the key " + testUserKey + " is: " + janeName);
//      }//if-else
//      System.out.println();
//
//      // Write data to file
//      success = Data.writeData(Config.getTestFile(), testData);
//      if (success)
//      {
//         System.out.println("Data was written successfully");
//      } else
//      {
//         System.out.println("Error writing data");
//      }//if-else
//
//      // Get data array from file
//      String[] data = Data.getDataArray(Config.getUserFile(), testUserKey);
//      if (data != null)
//      {
//         System.out.println("The number of values in the array is: " + data.length);
//         System.out.println("The data array is:");
//         for (String value : data)
//         {
//            System.out.println(value);
//         }//for
//      } else
//      {
//         System.out.println("Data not found");
//      }//if-else

      // Delete a line from file
      success = Data.deleteLine(Config.getDataFile(), testDataToDelete);

      // Check if the data was deleted successfully
      if (success)
      {
         // Display success message
         System.out.println("Data was deleted successfully");
      } else
      {
         // Display error message
         System.out.println("Error deleting data");
      }//if-else
   }//main
}//class
