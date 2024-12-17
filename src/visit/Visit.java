/****
 ***** Created by A Kane on 06/12/2024
 ***** Visit Class and Methods
 *****/

package visit;

import common.Prompt;
import data.Write;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

import static data.Read.readFromDisk;

public class Visit
{
   // Declare the path to the metrics data file
   final String PATH_METRICS_DATA = "data/visit.txt";

   // Declare the new line character for splitting the evaluation notes
   private static final String NEW_LINE = "nl_";

   // Declare attributes
   private long visitId;
   private long patientId;
   private long doctorId;
   private Date date;
   private double bloodSugar;
   private double footTemperature;
   private char ulcers;
   private int diabeticType;
   private String evaluation;

   /**
    * Method to generate a unique ID for the visit
    *
    * @return - the generated ID
    */
   private long generateId()
   {
      // Return the absolute value of the most significant bits of a random UUID
      return Math.abs(UUID.randomUUID().getMostSignificantBits() % 10000000);
   }// generateId

   //default constructor
   public Visit()
   {
      this.visitId = generateId();
   }

   //constructor with Ids
   public Visit(long patientId, long doctorId)
   {
      this.visitId = generateId();
      this.patientId = patientId;
      this.doctorId = doctorId;
   }//constructor

   //constructor with all attributes
   public Visit(int visitId, int patientId, int doctorId, Date date, int diabeticType,
                double bloodSugar, double footTemperature, String evaluation)
   {
      this.visitId = visitId;
      this.patientId = patientId;
      this.doctorId = doctorId;
      this.date = date;
      this.diabeticType = diabeticType;
      this.bloodSugar = bloodSugar;
      this.footTemperature = footTemperature;
      this.evaluation = evaluation;
   }//constructor

   /**
    * Method to write the metrics to the file
    *
    * @return - true if the metrics are written successfully, false otherwise
    */
   private boolean writeMetrics()
   {
      // Declare variables, date format for saving to file
      DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
      String dateString = df.format(date);

      String data = visitId + ";" +
              dateString + ";" +
              patientId + ";" +
              doctorId + ";" +
              bloodSugar + ";" +
              footTemperature + ";" +
              ulcers + ";" +
              diabeticType + ";" +
              evaluation;

      return Write.writeToDisk(PATH_METRICS_DATA, data);
   }

   // Getters
   protected double getBloodSugar()
   {
      return bloodSugar;
   }//getBloodSugar

   protected double getFootTemperature()
   {
      return footTemperature;
   }//getFootTemperature

   protected char getUlcers()
   {
      return ulcers;
   }//getUlcers

   protected int getDiabeticType()
   {
      return diabeticType;
   }//getDiabeticType

   /**
    * Method to register the metrics for a patient visit
    */
   public void registerMetrics()
   {
      bloodSugar = Prompt.getDouble("-Please enter patient's blood glucose level: ");
      footTemperature = Prompt.getDouble("-Please enter patient's foot temperature (celsius): ");
      ulcers = Prompt.getChar("-Does patient have ulcers? (Y/N): ");
      diabeticType = Prompt.getInt("-Is patient type 1 or type 2 diabetic? (please enter 1 or 2): ");
      date = new Date();

      // Ask for evaluation notes to the doctor
      //evaluation = Prompt.getText("-Please enter any additional evaluation notes: ");
      // Replace any semicolons with dashes for preservation of data
      evaluation = Evaluate.evaluateMetrics(this);
      evaluation = evaluation.replace(";", "-");

      if (writeMetrics())
      {
         System.out.println("Metrics saved successfully");
      } else
      {
         System.out.println("Error saving metrics, please try again");
      }
   }

   /**
    * Method to read the metrics for a patient
    *
    * @param patientId - the ID of the patient
    */
   public void readMetrics(Long patientId)
   {
      // Get the data for the patient
      String[] data = getDataForPatient(patientId);

      // Check if the data is null
      if (data == null)
      {
         Prompt.showApplicationMessage("Error reading data");
         return;
      }

      // Print the data for the patient
      for (String line : data)
      {
         String[] values = line.split(";");

         System.out.println("---------------------------------------------------------------------------------");
         System.out.println("Visit Details:");
         System.out.println("-Visit Time: " + values[1]);
         System.out.println("-Blood Sugar: " + values[4] + " mg/dL");
         System.out.println("-Foot Temperature: " + values[5] + "°c");
         System.out.println("-Patient Ulcers?: " + values[6]);
         System.out.println("-Patient Diabetic Type: " + values[7]);
         String[] evaluation = values[8].split(NEW_LINE);
         for (String ev : evaluation)
         {
            System.out.println(ev);
         }
         //System.out.println(values[8]);
         System.out.println("---------------------------------------------------------------------------------");
      }
   }

   /**
    * Method to get the data for a patient
    *
    * @param patientId - the ID of the patient
    * @return - the data for the patient
    */
   public String[] getDataForPatient(long patientId)
   {
      // Declare variables
      int count = 0;
      String patientIdString = Long.toString(patientId);

      // Read the data from the file
      String data = readFromDisk(PATH_METRICS_DATA);

      // Check if the data is null. In this case, return null (no data to process)
      if (data == null)
      {
         return null;
      }

      // Count the number of lines that contain the patient ID
      for (String line : data.split("\n"))
      {
         // Check if the line contains the patient ID
         if (line.contains(patientIdString))
         {
            count++;
         }
      }

      // Create an array to store the patient data
      String[] patientData = new String[count];
      count = 0;

      // Store the lines that contain the patient ID
      for (String line : data.split("\n"))
      {
         // Check if the line contains the patient ID
         if (line.contains(patientIdString))
         {
            patientData[count] = line;
            count++;
         }
      }

      // Return the patient data
      return patientData;
   }

}//class
