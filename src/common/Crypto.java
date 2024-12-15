/****
 ***** Created by Ronan Meenan on 26/11/24
 ***** Crypto class for generating hash values (used for password hashing).
 ***** Using a basic algorithm to generate a hash value shifting bits and adding characters (Based in djb2 code
 ***** from http://www.cse.yorku.ca/~oz/hash.html)
 *****/

package common;

public class Crypto
{
   /**
    * Method to generate a hash value from a given password
    * @param password - the password to hash
    * @return - the hashed password
    */
   public static String generateHash(String password)
   {
      // Check if password is null or empty
      if (password == null || password.isEmpty())
      {
         // In case of null or empty password, return empty string
         return "";
      }//if

      // Convert password to char array
      char[] chars = password.toCharArray();

      // Initial seed value for algorithm
      long hash = 1234;

      // Iteration over each character in the given string
      for (char c : chars)
      {
         // Move a determined number of bits to the left (5) and add the character value
         hash = ((hash << 5) + hash) + (int) c;
      }//for

      // Validate positive value before converting to hexadecimal
      hash = Math.abs(hash);

      // Convert to hexadecimal string
      return Long.toHexString(hash);
   }
}//class
