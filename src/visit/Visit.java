package visit;

import common.Prompt;
import data.Write;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

import static data.Read.readFromDisk;

/****
 ***** Updated by A Kane on 06/12/2024
 ***** Visit Class and Methods
 *****/


public class Visit
{
   final String PATH_METRICS_DATA= "data/visit.txt";
   private static final String NEW_LINE="nl_";

   private long visitId;
   private long patientId;
   private long doctorId;
   private Date date;
   private double bloodSugar;
   private double footTemperature;
   private char ulcers;
   private int diabeticType;
   private String evaluation;

   private long generateId() {
      return Math.abs(UUID.randomUUID().getMostSignificantBits() % 10000000);
   }// generateId

   //default constructor
   public Visit(){
      this.visitId = generateId();
   }

   //constructor w/ IDs
   public Visit(long patientId, long doctorId) {
      this.visitId = generateId();
      this.patientId = patientId;
      this.doctorId = doctorId;
   }//constructor

   public Visit(int visitId,int patientId, int doctorId, Date date, int diabeticType,
                double bloodSugar, double footTemperature, String evaluation) {
      this.visitId = visitId;
      this.patientId = patientId;
      this.doctorId = doctorId;
      this.date = date;
      this.diabeticType = diabeticType;
      this.bloodSugar = bloodSugar;
      this.footTemperature = footTemperature;
      this.evaluation = evaluation;
   }//constructor

   // Private method to write metrics to file
   private boolean writeMetrics() {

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

   protected double getBloodSugar(){
      return bloodSugar;
   }//getBloodSugar

   protected double getFootTemperature(){
      return footTemperature;
   }//getFootTemperature

   protected char getUlcers(){
      return ulcers;
   }//getUlcers

   protected int getDiabeticType(){
      return diabeticType;
   }//getDiabeticType

   public void printMetrics() {
      System.out.println("---------------------------------------------------------------------------------");
      System.out.println("Visit Details:");
      System.out.println("-Visit ID: " + visitId);
      System.out.println("-Doctor Id: " + doctorId);
      System.out.println("-Patient Id: " + patientId);
      System.out.println("-Visit Time: " + date);
      System.out.println("-Blood Sugar: " + bloodSugar + " mg/dL");
      System.out.println("-Foot Temperature: " + footTemperature + "°c");
      System.out.println("-Patient Ulcers?: " + ulcers);
      System.out.println("-Patient Diabetic Type: " + diabeticType);
      System.out.println(evaluation);
   }

   // Method to register metrics
   public void registerMetrics() {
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

      if (writeMetrics()) {
         System.out.println("Metrics saved successfully");
      } else {
         System.out.println("Error saving metrics, please try again");
      }
   }

   public void readMetrics(Long patientId ) {

      String[] data = getDataForPatient(patientId);

      if (data == null) {
         System.out.println("Error reading data");
         return;
      }
      for (String line : data) {
         String[] values = line.split(";");

         System.out.println("---------------------------------------------------------------------------------");
         System.out.println("Visit Details:");
         System.out.println("-Visit Time: " + values[1]);
         System.out.println("-Blood Sugar: " + values[4] + " mg/dL");
         System.out.println("-Foot Temperature: " + values[5] + "°c");
         System.out.println("-Patient Ulcers?: " + values[6]);
         System.out.println("-Patient Diabetic Type: " + values[7]);
         String[] evaluation = values[8].split(NEW_LINE);
         for (String ev:evaluation){
            System.out.println(ev);
         }
         //System.out.println(values[8]);
         System.out.println("---------------------------------------------------------------------------------");
      }
   }

   public String[] getDataForPatient(long patientId)
   {
      // Declare variables
      int count = 0;
      String patientIdString = Long.toString(patientId);

      // Read the data from the file
      String data = readFromDisk(PATH_METRICS_DATA);
      if (data.equals("Error")) {
         return null;
      }

      // Count the number of lines that contain the patient ID
      for (String line : data.split("\n")) {
         if (line.contains(patientIdString)) {
            count++;
         }
      }

      // Create an array to store the patient data
      String[] patientData = new String[count];
      count = 0;

      // Store the lines that contain the patient ID
      for (String line : data.split("\n")) {
         if (line.contains(patientIdString)) {
            patientData[count] = line;
            count++;
         }
      }

      return patientData;
   }

}//class
