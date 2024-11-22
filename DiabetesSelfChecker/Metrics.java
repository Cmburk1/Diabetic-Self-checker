package DiabetesSelfChecker;

/****
 ***** Created by pcurr on 22/11/2024
 ***** UPDATE PROGRAM DESCRIPTION
 *****/
public class Metrics {
   private String patientName;
   private int patientAge;
   private double bloodSugar;
   private double footTemperature;
   private char ulcers;
   private int diabeticType;


   public void collectMetrics(String patient) {
      patientName = patient;
      patientAge = Prompt.getInt("-Please input patient age: ");
      bloodSugar = Prompt.getDouble("-Please enter patient's blood glucose level: ");
      footTemperature = Prompt.getDouble("-Please enter patient's foot temperature (celsius): ");
      ulcers = Prompt.getChar("-Does patient have ulcers? (Y/N): ");
      diabeticType = Prompt.getInt("-Is patient type 1 or type 2 diabetic? (please enter 1 or 2): ");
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
      System.out.println("Patient Details:");
      System.out.println("-Patient Name: " + patientName);
      System.out.println("-Patient Age: " + patientAge);
      System.out.println("-Blood Sugar: " + bloodSugar + " mg/dL");
      System.out.println("-Foot Temperature: " + footTemperature + "°c");
      System.out.println("-Patient Ulcers?: " + ulcers);
      System.out.println("-Patient Diabetic Type: " + diabeticType);
   }
}//class
