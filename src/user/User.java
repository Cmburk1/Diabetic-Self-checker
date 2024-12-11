/****
 ***** Created by Group 2 on 15/11/2024
 ***** Diabetes Application
 *****/

package user;

import common.Crypto;
import common.Helper;
import data.Config;
import data.Data;

import java.text.SimpleDateFormat;
import java.util.Date;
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

   public User(String name, String type, String email, String passwordHash)
   {
      this.id = generateId();
      this.type = type;
      this.name = name;
      this.email = email;
      this.passwordHash = passwordHash;
   }//User constructor

   public User(Long id, String name, String type, String email, String passwordHash)
   {
      this.id = id;
      this.type = type;
      this.name = name;
      this.email = email;
      this.passwordHash = passwordHash;
   }//User constructor

   private long generateId()
   {
      // Random Id with module 100000000 for 8 digits length
      return Math.abs(UUID.randomUUID().getMostSignificantBits() % 100000000);
   }// generateId

   public static User getUser(String key)
   {
      String[] data = Data.getDataArray(Config.getUserFile(), key);

      if (data != null && data.length != 0)
      {
         Long id = Long.parseLong(key);

         // Check the type of the user to return the specific object (Doctor or Patient)
         if (data[1].equals("Doctor"))
         {
            return new Doctor(id, data[0], data[1], data[2], data[3], data[4]);
         } else if (data[1].equals("Patient"))
         {
            Date birthDate = Helper.dateFromString(data[4]);
            return new Patient(id, data[0], data[1], data[2], data[3], birthDate);
         } else {
            return null;
         }
      }

   return null;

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

//   public boolean registerUser(String additionalInfo)
//   {
//      // Generate the id for the new user
//      long id = generateId();
//
//      String data = id + ":" +
//              this.name + "," +
//              this.type + "," +
//              this.email + ","
//              + this.passwordHash + ","
//              + additionalInfo;
//
//      return Data.writeData(Config.getUserFile(), data);
//   }// registerUser

   protected String createDataString()
   {
      return id + Data.SEPARATOR_OF_KEYS +
              name + Data.SEPARATOR_OF_VALUES +
              type + Data.SEPARATOR_OF_VALUES +
              email + Data.SEPARATOR_OF_VALUES
              + passwordHash;
   }//createDataString

   public String toString()
   {
      return  "\n\tname:\t\t" + name +
               "\n\ttype:\t\t" + type +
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

   public String getLoggedUserId()
   {
      return Data.getKeyByValue(Config.getUserFile(), this.email);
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

   public boolean register()
   {
      if (this instanceof Doctor doctor)
      {
         return doctor.register();
      } else if (this instanceof Patient patient)
      {
         return patient.register();
      } else
      {
         return false;
      }
   }// register
}//class
