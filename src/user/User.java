package user;

import data.Data;

import java.io.IOException;
import java.util.Scanner;
import java.util.UUID;

/****
 ***** Created by pcurr on 15/11/2024
 ***** ABSTRACT SUPERCLASS
 *****/

public class User {

   /*Having user as superclass ensures reusability we can add other user types in future if need be e.g.
   admin, nurse, auditor, carer etc...

   Also allows simple abstract methods to be overridden by details in subclasses with more specific information
    */

   long id; //unique reference we'll generate for patient or expect to be provided for doctor
   String type;// i.e. patient, doctor, nurse, carer
   String name;// either patient or doctor
   String mail;

   public User() {
   }

   public User(String type, String name) {
      this.type = type;
      this.name = name;
      this.id = generateId();
   }

   private long generateId(){
      return UUID.randomUUID().getMostSignificantBits() & Long.MAX_VALUE;
   }// generateId

   public String findUser(String mail) throws IOException
   {
      return Data.getData("./data/user.txt", mail);
   }

   public boolean login(String mail, String password) throws IOException
   {
      String dataApiKey = Data.getData("./data/user.txt", mail);
      System.out.println(dataApiKey);

      return false;
   }
}//class
