/****
 ***** Created by Group 2 on 15/11/2024
 ***** Diabetes Application
 *****/

package user;

import common.Helper;
import data.Config;
import data.Data;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Patient extends User
{
   //create metrics Object
   private Date birthDate;

   public Patient(String name, String type, String email, String passwordHash, Date birthDate)
   {
      super(name, type, email, passwordHash);
      this.birthDate = birthDate;
   }//constructor

   public Patient(Long id, String name, String type, String email, String passwordHash, Date birthDate)
   {
      super(id, name, type, email, passwordHash);
      this.birthDate = birthDate;
   }//constructor

   public Patient()
   {

   }

   protected double calculateAge()
   {
      //calculate age from birthdate
      long ageInMillis = new Date().getTime() - birthDate.getTime();
      return (double) ageInMillis / (1000L * 60 * 60 * 24 * 365);
   }//calculateAge;

   public long getId()
   {
      return super.getId();
   }//getID

   public String getIdInString()
   {
      return String.valueOf(super.getId());
   }//getID

   public String toString()
   {
      return super.toString() +
              "\n\tdate of birth:\t" + getBirthDate();
   }//toString

   public String getBirthDate()
   {
      DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
      return df.format(birthDate);
   }

   public void setEmail(String patientEmail)
   {
      super.setEmail(patientEmail);
   }

   public void setId(String keyByValue)
   {
      super.setId(Long.parseLong(keyByValue));
   }

   public String getEmail()
   {
      return super.getEmail();
   }

   public boolean register()
   {
      String data = super.createDataString() + Data.SEPARATOR_OF_VALUES + Helper.dateToString(birthDate);
      return Data.writeData(Config.getUserFile(), data);
   }// register
}//class
