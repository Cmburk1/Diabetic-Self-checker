/****
 ***** Created by Paul Curran on 15/11/2024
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
   // Attributes
   private Date birthDate;

   /**
    * Constructor for the Patient class
    *
    * @param name         The name of the patient
    * @param type         The type of the patient
    * @param email        The email of the patient
    * @param passwordHash The password hash of the patient
    * @param birthDate    The birthdate of the patient
    */
   public Patient(String name, String type, String email, String passwordHash, Date birthDate)
   {
      // Call the constructor of the superclass
      super(name, type, email, passwordHash);

      // Set the birthdate
      this.birthDate = birthDate;
   }

   /**
    * Constructor for the Patient class
    *
    * @param id           The ID of the patient
    * @param name         The name of the patient
    * @param type         The type of the patient
    * @param email        The email of the patient
    * @param passwordHash The password hash of the patient
    * @param birthDate    The birthdate of the patient
    */
   public Patient(Long id, String name, String type, String email, String passwordHash, Date birthDate)
   {
      // Call the constructor of the superclass
      super(id, name, type, email, passwordHash);

      // Set the birth date
      this.birthDate = birthDate;
   }//constructor

   // Default constructor
   public Patient()
   {
   }

   /**
    * Method to register the patient
    *
    * @return True if the patient is sucessfully registered, false otherwise
    */
   public boolean register()
   {
      String data = super.createDataString() + Data.SEPARATOR_OF_VALUES + Helper.dateToString(birthDate);
      return Data.writeData(Config.getUserFile(), data);
   }//register

   /**
    * Method to calculate the age of the patient
    *
    * @return The age of the patient
    */
   protected double calculateAge()
   {
      //calculate age from birthdate
      long ageInMillis = new Date().getTime() - birthDate.getTime();
      return (double) ageInMillis / (1000L * 60 * 60 * 24 * 365);
   }//calculateAge;

   /**
    * Method to get the ID of the patient
    *
    * @return The ID of the patient
    */
   public long getId()
   {
      return super.getId();
   }//getID

   /**
    * Method to get the information of the patient (overriding the toString method)
    *
    * @return The string representation of the patient
    */
   public String toString()
   {
      //return the information of the patient
      return super.toString() + "\n\tdate of birth:\t" + getBirthDate() + "\n\tage:\t\t" + calculateAge();
   }//toString

   // Getter and setter methods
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
}//class
