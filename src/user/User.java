package user;

import common.Crypto;
import data.Data;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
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
   String password;
   String passwordHash;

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
      String[] data = Data.getData("./data/user.txt", email).split(",");

      if (data.length == 0)
      {
         return null;
      }

      System.out.println(Arrays.toString(data));

      return new User(data[0], data[1], data[2], data[3]);
   }//getUser


   public boolean login(String password)
   {
      String userKey = Data.getKeyByValue("./data/user.txt", this.email);

      return checkPassword(userKey, password);
   }//Login

   private boolean checkPassword(String userKey, String password)
   {
      String userPasswordHash = Data.getValue("./data/user.txt", userKey, 3);
      String passwordHash = Crypto.generateHash(password);

      if (passwordHash.equals(userPasswordHash))
      {
         return true;
      }
      return false;
   }//CheckPassword

   public void register(String additionalInfo)
   {
      try (BufferedWriter writer = new BufferedWriter(new FileWriter("./data/user.txt", true)))
      {
         writer.write(id + ":" + this.name + "," + this.type + "," + this.email + "," + this.passwordHash + "," + additionalInfo);
         writer.newLine();
         System.out.println("You have successfully registered!");
      } catch (IOException e)
      {
         System.out.println("Registration failed, please restart application and try again.");
         e.printStackTrace();
      }//catch
   }//registerUser

   public String toString()
   {
      return "type:\t" + type +
              "\nname:\t" + name +
              "\nemail:\t" + email;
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
}//class
