package common;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/****
 ***** Created by Eduardo González Jaimes on 11/28/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class Crypto
{
   // Custom hash method using a simple mixing algorithm
   public static String generateHash(String password)
   {
      if (password == null || password.isEmpty())
      {
         return "";
      }

      // Convert password to char array for manipulation
      char[] chars = password.toCharArray();

      // Initial seed value
      long hash = 5381;

      // Custom hashing algorithm inspired by djb2 hash
      for (char c : chars)
      {
         // Left shift 5 bits, add original hash, then add current character
         hash = ((hash << 5) + hash) + (int) c;
      }

      // Ensure positive number and convert to hex
      hash = Math.abs(hash);

      // Convert to hexadecimal string
      return Long.toHexString(hash);
   }
}//class
