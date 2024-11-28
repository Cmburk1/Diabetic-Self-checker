package common;

import static common.Crypto.generateHash;

/****
 ***** Created by Eduardo González Jaimes on 11/28/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class CryptoTest
{
   public static void main(String[] args)
   {
      String password = "123456";
      String hashedPassword = generateHash(password);
      System.out.println("Original Password: " + password);
      System.out.println("Hashed Password: " + hashedPassword);

      password = "987654";
      hashedPassword = generateHash(password);
      System.out.println("Original Password: " + password);
      System.out.println("Hashed Password: " + hashedPassword);
   }//main
}//class
