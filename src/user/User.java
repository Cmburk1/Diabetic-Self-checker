package user;

import common.Crypto;
import data.Data;

import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;
import java.util.UUID;

/****
 ***** Created by pcurr on 15/11/2024
 ***** ABSTRACT SUPERCLASS
 *****/

public class User
{

   /*Having user as superclass ensures reusability we can add other user types in future if need be e.g.
   admin, nurse, auditor, carer etc...

   Also allows simple abstract methods to be overridden by details in subclasses with more specific information
    */

   long id; //unique reference we'll generate for patient or expect to be provided for doctor
   String type;// i.e. patient, doctor, nurse, carer
   String name;// either patient or doctor
   String email;
   String passwordHash;

   public User()
   {
   }

   public User(String type, String name)
   {
      this.type = type;
      this.name = name;
      this.id = generateId();
   }

   public User(String name, String type, String email, String passwordHash)
   {
      this.type = type;
      this.name = name;
      this.email = email;
      this.passwordHash = passwordHash;
      this.id = generateId();
   }

   private long generateId()
   {
      return Math.abs(UUID.randomUUID().getMostSignificantBits() % 100000000);
   }// generateId

   public static User getUser(String email)
   {
      String[] data = Data.getData("./data/user.txt", email).split(",");

      System.out.println(Arrays.toString(data));

      return new User(data[0], data[1], data[2], data[3]);
   }

   public boolean login(String password)
   {
      String userKey = Data.getKeyByValue("./data/user.txt", this.email);

      return checkPassword(userKey, password);
   }

   private boolean checkPassword(String userKey, String password)
   {
      String userPasswordHash = Data.getValue("./data/user.txt", userKey, 3);
      String passwordHash = Crypto.generateHash(password);

      System.out.println("User password hash: " + userPasswordHash);

      if (passwordHash.equals(userPasswordHash))
      {
         return true;
      }
      return false;
   }

   public String toString()
   {
      return "User{" +
              "id=" + id +
              ", type='" + type + '\'' +
              ", name='" + name + '\'' +
              ", email='" + email + '\'' +
              ", passwordHash='" + passwordHash + '\'' +
              '}';
   }
}//class
