/****
 ***** Created by Paul Curran on 22/11/2024
 ***** Diabetes Application
 *****/

package visit;

public class Evaluate
{
   //Class final variables for thresholds
   private static final double HIGH_BLOOD_SUGAR = 180.0; // mg/dL
   private static final double LOW_BLOOD_SUGAR = 70.0; // mg/dL
   private static final double NORMAL_FOOT_TEMP = 33.0; // Celsius
   private static final double HIGH_FOOT_TEMP = 37.0;
   /// / Celsius

   // Define new line constant (for formatting)
   private static final String NEW_LINE = "nl_";

   /**
    * Method to evaluate the metrics of a patient visit
    *
    * @param visit - the visit object
    * @return - the evaluation of the visit
    */
   public static String evaluateMetrics(Visit visit)
   {

      // Create a StringBuilder to store the evaluation
      StringBuilder evaluation = new StringBuilder("Patient Evaluation: ");

      // Access metrics data via getters
      double bloodSugar = visit.getBloodSugar();
      double footTemperature = visit.getFootTemperature();
      char ulcers = visit.getUlcers();
      int diabeticType = visit.getDiabeticType();

      // Append new line to evaluation
      evaluation.append(NEW_LINE);

      //Evaluate blood sugar
      // Check if blood sugar is high, low or normal
      if (bloodSugar > HIGH_BLOOD_SUGAR)
      {
         evaluation.append("-HIGH BLOOD SUGAR DETECTED. Review patient diet and medication.");
      }//if

      // Check if blood sugar is low
      else if (bloodSugar < LOW_BLOOD_SUGAR)
      {
         evaluation.append("-LOW BLOOD SUGAR DETECTED. Please check with GP.");
      }//else-if
      else
      {
         evaluation.append("-Blood sugar normal. \n");
      }//else

      //Append new line to evaluation
      evaluation.append(NEW_LINE);

      //Evaluate foot temperature
      // Check if foot temperature is high, low or normal
      if (footTemperature > HIGH_FOOT_TEMP)
      {
         evaluation.append("-ELEVATED FOOT TEMPERATURE. Risk of infection please check with GP. ");
      }//if
      else if (footTemperature < NORMAL_FOOT_TEMP)
      {
         evaluation.append("-LOW FOOT TEMPERATURE. Possible circulation issues, please check with GP. ");
      }//else-if
      else
      {
         evaluation.append("-Foot temperature normal. ");
      }//else

      //Append new line to evaluation
      evaluation.append(NEW_LINE);

      //Evaluate ulcers
      if (ulcers == 'Y' || ulcers == 'y')
      {
         evaluation.append("-ULCERS REPORTED, Please check with GP as matter of urgency. ");
      }//if
      else
      {
         evaluation.append("-No ulcers reported.");
      }//else

      //Append new line to evaluation
      evaluation.append(NEW_LINE);

      //Evaluate diabetic type
      if (diabeticType == 1)
      {
         evaluation.append("-TYPE 1 DIABETIC. Ensure insulin usage properly managed.");
      }//if
      else if (diabeticType == 2)
      {
         evaluation.append("-TYPE 2 DIABETIC. Focus on diet and exercise levels and continue to monitor.");
      }//else-if
      else
      {
         evaluation.append("-UNKNOWN TYPE PROVIDED (").append(diabeticType).append("), please validate input.");
      }//else

      //Return the evaluation as a string
      return evaluation.toString();
   }//evaluateMetrics

}//class
