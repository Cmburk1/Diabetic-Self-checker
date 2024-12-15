/****
 ***** Created by Ronan Meenan on 26/11/24
 ***** Test class for the Crypto class (generateHash method).
 *****/

package common;

import static common.Crypto.generateHash;

public class CryptoTest
{
   public static void main(String[] args)
   {
      // Declare variable
      String password = "123456";

      // Generate hash value from password
      String hashedPassword = generateHash(password);

      // Display original and hashed password
      System.out.println("Original Password: " + password);
      System.out.println("Hashed Password: " + hashedPassword);
   }//main
}//class
