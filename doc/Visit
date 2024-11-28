/****
 ***** created by Ciaran on {26/11/2024}
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/
public class Visit {
   private int visitId;
   private int patientId;
   private int doctorId;
   private String date;
   private String time;
   private int diabeticType;
   private double bloodGlucose;
   private double footTemperature;
   private String recommendation;
   private String alert;
   private String notes;

   //constructor
   public Visit(int visitId,int patientId, int doctorId, String date, String time, int diabeticType,
                double bloodGlucose, double footTemperature, String recommendation, String alert, String notes) {
      this.visitId = visitId;
      this.patientId = patientId;
      this.doctorId = doctorId;
      this.date = date;
      this.time = time;
      this.diabeticType = diabeticType;
      this.bloodGlucose = bloodGlucose;
      this.footTemperature = footTemperature;
      this.recommendation = recommendation;
      this.alert = alert;
      this.notes = notes;
   }//constructor

   //Getters and setters
   public int getVisitId() {
      return visitId;
   }//getVisitId

   public void setVisitId(int visitId) {
      this.visitId = visitId;
   }//setVisitId

   public int getPatientId() {
      return patientId;
   }//getPatientId

   public void setPatientId(int patientId) {
      this.patientId = patientId;
   }//setPatientId

   public int getDoctorId() {
      return doctorId;
   }//getDoctorId

   public void setDoctorId(int doctorId) {
      this.doctorId = doctorId;
   }//setDoctorId

   public String getDate() {
      return date;
   }//getDate

   public void setDate(String date) {
      this.date = date;
   }//setDate

   public String getTime() {
      return time;
   }//getTime

   public void setTime(String time) {
      this.time = time;
   }//setTime

   public int getDiabeticType() {
      return diabeticType;
   }//getDiabeticType

   public void setDiabeticType(int diabeticType) {
      this.diabeticType = diabeticType;
   }//setDiabeticType

   public double getBloodGlucose() {
      return bloodGlucose;
   }//geBloodGlucose

   public void setBloodGlucose(double bloodGlucose) {
      this.bloodGlucose = bloodGlucose;
   }//setBloodGlucose

   public double getFootTemperature() {
      return footTemperature;
   }//getFootTemperature

   public void setFootTemperature(double footTemperature) {
      this.footTemperature = footTemperature;
   }//setFootTemperature

   public String getRecommendation() {
      return recommendation;
   }//getRecommendation

   public void setRecommendation(String recommendation) {
      this.recommendation = recommendation;
   }//setRecommendation

   public String getAlert() {
      return alert;
   }//getAlert

   public void setAlert(String alert) {
      this.alert = alert;
   }//setAlert

   public String getNotes() {
      return notes;
   }//getNotes

   public void setNotes(String notes) {
      this.notes = notes;
   }//setNotes

   //Methods

   public void evaluatePatient() {
      if (bloodGlucose > 10.0 || footTemperature > 38.0) {
         alert = "High Risk";
         System.out.println("You are of high risk, please contact your doctor");
      }//if
      else if (bloodGlucose > 7.5 || footTemperature > 38.0) {
         alert = "Medium Risk";
         System.out.println("You are medium risk, please contact your podiatrist");
      }//if
      else {
         alert = "Low Risk";
         System.out.println("You are of low risk, continue to monitor");
      }//else

   }//evaluatePatient

   public void takeMetrics() {


   }//takeMetrics

   public void checkRecommendation() {


   }//checkRecommendation


   public String toString() {
      return "visit"  +
              "visitId = " + visitId +
              ", patientId = "+ patientId +
              ", doctorId = " + doctorId +
              ", date = '" + date + '\'' +
              ", time = '" + time + '\'' +
              ", diabetic type = " + diabeticType +
              ", blood glucose = " + bloodGlucose +
              ", foot temperature = " + footTemperature +
              ", recommendation = '" + recommendation + '\'' +
              ", alert = '" + alert + '\'' +
              ", notes = '" + notes + '\'' +
              '}';
   }//toString


}//class
