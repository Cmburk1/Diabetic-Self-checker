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
   String passwordHash;

   public User()
   {
   }//default constructor

   public User(String type, String name)
   {
      this.type = type;
      this.name = name;
      this.id = generateId();
   }//user defined constructor

   public User(String name, String type, String email, String passwordHash)
   {
      this.type = type;
      this.name = name;
      this.email = email;
      this.passwordHash = passwordHash;
      this.id = generateId();
   }//user defined constructor

   private long generateId()
   {
      // Random Id with module 100000000 for 8 digits length
      return Math.abs(UUID.randomUUID().getMostSignificantBits() % 100000000);
   }// generateId

   public static User getUser(String email)
   {
      String[] data = Data.getData("./data/user.txt", email).split(",");

      System.out.println(Arrays.toString(data));

      return new User(data[0], data[1], data[2], data[3]);
   }//getUserData

   public boolean login(String password)
   {
      String userKey = Data.getKeyByValue("./data/user.txt", this.email);

      return checkPassword(userKey, password);
   }//getLoginDetails

   private boolean checkPassword(String userKey, String password)
   {
      String userPasswordHash = Data.getValue("./data/user.txt", userKey, 3);
      String passwordHash = Crypto.generateHash(password);

      if (passwordHash.equals(userPasswordHash))
      {
         return true;
      }//if
      return false;
   }//checkPassword



   public void register(String additionalInfo){
      try(BufferedWriter writer = new BufferedWriter(new FileWriter("./data/user.txt", true))){
         writer.write(this.passwordHash + ":" + this.name + "," + this.type + "," + this.email + "," + this.id + "," + additionalInfo);
         writer.newLine();
         System.out.println("You have successfully registered!");
      } catch (IOException e){
         System.out.println("Registration failed, please restart application and try again.");
         e.printStackTrace();
      }//catch
   }//registerUser

   public String toString()
   {
      return "User information:\n" +
              "id:\t" + id +
              "\ntype:\t" + type +
              "\nname:\t" + name +
              "\nemail:\t" + email;
   }
}//class
