/****
 ***** Created by Paul Curran on 15/11/2024
 ***** Diabetes Application
 *****/

package user;

import data.Config;
import data.Data;

public class Doctor extends User
{
   // Attributes
   String practice;

   public Doctor(String name, String type, String email, String passwordHash, String practice)
   {
      super(name, type, email, passwordHash);
      this.practice = practice;
   }//constructor

   public Doctor(Long id, String name, String type, String email, String passwordHash, String practice)
   {
      super(name, type, email, passwordHash);
      this.practice = practice;
   }//constructor

   public long getId()
   {
      return super.getId();
   }//getID

   public String toString()
   {
      return super.toString()
              + "\n\tpractice:\t" + practice;
   }//toString

   public String getPractice()
   {
      return this.practice;
   }

   public boolean register()
   {
      String data = super.createDataString() + Data.SEPARATOR_OF_VALUES + practice;
      return Data.writeData(Config.getUserFile(), data);
   }// register
}//class
