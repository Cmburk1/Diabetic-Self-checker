/****
 ***** Created by Eduardo Gonzalez on 26/11/24
 ***** Crypto class for generating hash values
 *****/

package common;

public class Crypto
{
   /**
    * Method to generate a hash value from a given password
    *
    * @param password - the password to hash
    * @return - the hashed password
    */
   public static String generateHash(String password)
   {
      // Check if password is null or empty
      if (password == null || password.isEmpty())
      {
         return "";
      }//if

      // Convert password to char array
      char[] chars = password.toCharArray();

      // Initial seed value
      long hash = 1234;

      // Iterate over each character in the password for conversion
      for (char c : chars)
      {
         // Shift 5 bits, add original hash, then add current character
         hash = ((hash << 5) + hash) + (int) c;
      }//for

      // Ensure positive number and convert to hex
      hash = Math.abs(hash);

      // Convert to hexadecimal string
      return Long.toHexString(hash);
   }
}//class
