/****
 ***** Created by Group 2 on 15/11/2024
 ***** Diabetes Application
 *****/

package user;

import common.Crypto;
import data.Config;
import data.Data;
import java.util.UUID;

public class User
{
   /*Having user as superclass ensures reusability we can add other user types in future if need be e.g.
   admin, nurse, auditor, carer etc...

   Also allows simple abstract methods to be overridden by details in subclasses with more specific information
    */

   private long id; //unique reference we'll generate for patient or expect to be provided for doctor
   private String type;// i.e. patient, doctor, nurse, carer
   private String name;// either patient or doctor
   private String email;
   private String passwordHash;

   public User()
   {
   }//default constructor

   public User(String type, String name)
   {
      this.type = type;
      this.name = name;
      this.id = generateId();
   }//User constructor

   public User(String name, String type, String email, String passwordHash)
   {
      this.type = type;
      this.name = name;
      this.email = email;
      this.passwordHash = passwordHash;
      this.id = generateId();
   }//User constructor

   private long generateId()
   {
      // Random Id with module 100000000 for 8 digits length
      return Math.abs(UUID.randomUUID().getMostSignificantBits() % 100000000);
   }// generateId

   public static User getUser(String email)
   {
      String[] data = Data.getDataArray(Config.getUserFile(), email);

      if (data.length == 0)
      {
         return null;
      }

      // System.out.println(Arrays.toString(data));

      return new User(data[0], data[1], data[2], data[3]);
   }//getUser

   public static boolean login(String email, String password)
   {
      // Search for the user key
      String userKey = Data.getKeyByValue(Config.getUserFile(), email);

      // Call the checkPassword private method
      return checkPassword(userKey, password);
   }// Login

   // Check if the password corresponds to the user with the given key
   private static boolean checkPassword(String userKey, String password)
   {
      // Get the password hash from the data file
      String userPasswordHash = Data.getValue(Config.getUserFile(), userKey, 3);

      // Generate the hash for the given password
      String passwordHash = Crypto.generateHash(password);

      // Compare the two hashes
      return passwordHash.equals(userPasswordHash);
   }// CheckPassword

   public boolean registerUser(String additionalInfo)
   {
      // Generate the id for the new user
      long id = generateId();

      String data = id + ":" +
              this.name + "," +
              this.type + "," +
              this.email + ","
              + this.passwordHash + ","
              + additionalInfo;

      return Data.writeData(Config.getUserFile(), data);
   }// registerUser

   public String toString()
   {
      return "\ttype:\t\t" + type +
              "\n\tname:\t\t" + name +
              "\n\temail:\t\t" + email;
   }//toString

   public String getName()
   {
      return name;
   }

   public String getType()
   {
      return type;
   }

   public long getId()
   {
      return id;
   }

   protected void setEmail(String email)
   {
      this.email = email;
   }

   protected void setId(long id)
   {
      this.id = id;
   }

   protected String getEmail()
   {
      return email;
   }
}//class
