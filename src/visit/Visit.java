package visit;

import common.Prompt;

import java.sql.Time;
import java.util.Date;
import java.util.UUID;

/****
 ***** Updated by A Kane on 06/12/2024
 ***** Visit Class and Methods
 *****/


public class Visit
{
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

   public void registerMetrics(long patientId) {
      bloodSugar = Prompt.getDouble("-Please enter patient's blood glucose level: ");
      footTemperature = Prompt.getDouble("-Please enter patient's foot temperature (celsius): ");
      ulcers = Prompt.getChar("-Does patient have ulcers? (Y/N): ");
      diabeticType = Prompt.getInt("-Is patient type 1 or type 2 diabetic? (please enter 1 or 2): ");
      date = new Date();
   }

   protected long getPatientId(){
      return patientId;
   }//getPatientId

   protected long getDoctorId(){
      return doctorId;
   }//getDoctorId

   protected long getVisitId(){
      return visitId;
   }//getVisitId

   protected Date getDate(){
      return date;
   }//getDate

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

   protected String getEvaluation(){
      return evaluation;
   }//getEvaluation

   protected void setPatientId(int patientId) {this.patientId = patientId;}//setPatientId

   protected void setDoctorId(int doctorId) {this.doctorId = doctorId;}//setDoctorId

   protected void setVisitId(long visitId) {this.visitId = visitId;}//setVisitId

   protected void setDate(Date date) {this.date = date;}//setDate

   protected void setBloodSugar(double bloodSugar) {this.bloodSugar = bloodSugar;}//setBloodSugar

   protected void setFootTemperature(double footTemperature) {this.footTemperature = footTemperature;}//setFootTemperature

   protected void setUlcers(char ulcers) {this.ulcers = ulcers;}//setUlcers

   protected void setDiabeticType(int diabeticType) {this.diabeticType = diabeticType;}//setDiabeticType

   protected void setEvaluation(String evaluation) {this.evaluation = evaluation;}//setEvaluation

   void askMetrics(){
      System.out.println("---------------------------------------------------------------------------------");
      System.out.println("Patient Specific Questions: ");;
      System.out.println();
      registerMetrics(patientId);
   }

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

   public Visit visit(long patientId, long doctorId){
            Visit visit = new Visit(patientId, doctorId);
            visit.registerMetrics(patientId);
            visit.setEvaluation(Evaluate.evaluateMetrics(visit));
            visit.printMetrics();
            return visit;
   }

}//class
