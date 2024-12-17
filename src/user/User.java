/****
 ***** Created by Paul Curran on 15/11/2024
 ***** Diabetes Application
 *****/

package user;

import common.Crypto;
import common.Helper;
import data.Config;
import data.Data;

import java.util.Date;
import java.util.UUID;

public class User
{
   /*Having user as superclass ensures reusability we can add other user types in future if need be e.g.
   admin, nurse, auditor, carer etc...
   Also allows simple abstract methods to be overridden by details in subclasses with more specific information
    */

   //Attributes
   private long id; //unique reference we'll generate for patient or expect to be provided for doctor
   private String type;// i.e. patient, doctor, nurse, carer
   private String name;// either patient or doctor
   private String email;
   private String passwordHash;

   //Constructors
   public User()
   {
   }

   /**
    * Constructor for the User class
    *
    * @param name         The name of the user
    * @param type         The type of the user
    * @param email        The email of the user
    * @param passwordHash The password hash of the user
    */
   public User(String name, String type, String email, String passwordHash)
   {
      this.id = generateId();
      this.type = type;
      this.name = name;
      this.email = email;
      this.passwordHash = passwordHash;
   }//User constructor

   /**
    * Constructor for the User class
    *
    * @param id           The ID of the user
    * @param name         The name of the user
    * @param type         The type of the user
    * @param email        The email of the user
    * @param passwordHash The password hash of the user
    */
   public User(Long id, String name, String type, String email, String passwordHash)
   {
      this.id = id;
      this.type = type;
      this.name = name;
      this.email = email;
      this.passwordHash = passwordHash;
   }//User constructor

   /**
    * Method to generate a unique ID for the user
    *
    * @return - the generated ID
    */
   private long generateId()
   {
      // Random Id with module 100000000 for 8 digits length
      return Math.abs(UUID.randomUUID().getMostSignificantBits() % 100000000);
   }//generateId

   public static User getUser(String key)
   {
      // Get the data array for the user with the given key
      String[] data = Data.getDataArray(Config.getUserFile(), key);

      // Check if the data array is not null and has at least one element
      if (data != null && data.length != 0)
      {
         // Get the id from the key
         Long id = Long.parseLong(key);

         // Check the type of the user to return the specific object (Doctor or Patient)
         if (data[1].equals("Doctor"))
         {
            // Return a new Doctor object with the data
            return new Doctor(id, data[0], data[1], data[2], data[3], data[4]);
         } else if (data[1].equals("Patient"))
         {
            // Return a new Patient object with the data
            Date birthDate = Helper.dateFromString(data[4]);
            return new Patient(id, data[0], data[1], data[2], data[3], birthDate);
         } else
         {
            // Return null if the type is not recognized
            return null;
         }//if-else
      }//if

      // Return null if the data array is null or empty
      return null;
   }//getUser

   /**
    * Method to login a user with the given email and password
    *
    * @param email    - the email of the user
    * @param password - the password of the user
    * @return - true if the login is successful, false otherwise
    */
   public static boolean login(String email, String password)
   {
      // Search for the user key
      String userKey = Data.getKeyByValue(Config.getUserFile(), email);

      // Call the checkPassword for validation of the given password
      return checkPassword(userKey, password);
   }//login

   /**
    * Method to check the password for the given user key
    *
    * @param userKey  - the key of the user
    * @param password - the password to check
    * @return - true if the password is correct, false otherwise
    */
   private static boolean checkPassword(String userKey, String password)
   {
      // Get the password hash from the data file
      String userPasswordHash = Data.getValue(Config.getUserFile(), userKey, 3);

      // Generate the hash for the given password
      String passwordHash = Crypto.generateHash(password);

      // Compare the two hashes
      return passwordHash.equals(userPasswordHash);
   }// checkPassword

   /**
    * Method to create a data string for the user
    * Used to write the user data to the file
    *
    * @return - the data string for the user
    */
   protected String createDataString()
   {
      return id + Data.SEPARATOR_OF_KEYS +
              name + Data.SEPARATOR_OF_VALUES +
              type + Data.SEPARATOR_OF_VALUES +
              email + Data.SEPARATOR_OF_VALUES
              + passwordHash;
   }//createDataString

   /**
    * Method to return the user as a string
    *
    * @return - the user as a string
    */
   public String toString()
   {
      // Return the information of the user as a string
      return "\n\tname:\t\t" + name +
              "\n\ttype:\t\t" + type +
              "\n\temail:\t\t" + email;
   }//toString

   //Getters and Setters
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

   /**
    * Method to register the user
    *
    * @return True if the user is successfully registered, false otherwise
    */
   public boolean register()
   {
      // Check if the user is a doctor or a patient to call the corresponding method
      if (this instanceof Doctor doctor)
      {
         // Call the doctor register method
         return doctor.register();
      } else if (this instanceof Patient patient)
      {
         // Call the patient register method
         return patient.register();
      } else
      {
         // Return false if the user is not a doctor or a patient
         return false;
      }
   }//register

}//class
