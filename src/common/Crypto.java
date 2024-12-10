/****
 ***** Created by Eduardo Gonzalez on 26/11/24
 ***** Crypto class for generating hash values
 *****/

package common;

public class Crypto
{
   public static String generateHash(String password)
   {
      if (password == null || password.isEmpty())
      {
         return "";
      }

      // Convert password to char array
      char[] chars = password.toCharArray();

      // Initial seed value
      long hash = 1234;

      for (char c : chars)
      {
         // Shift 5 bits, add original hash, then add current character
         hash = ((hash << 5) + hash) + (int) c;
      }

      // Ensure positive number and convert to hex
      hash = Math.abs(hash);

      // Convert to hexadecimal string
      return Long.toHexString(hash);
   }
}//class
