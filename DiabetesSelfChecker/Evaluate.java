package DiabetesSelfChecker;

/****
 ***** Created by pcurr on 22/11/2024
 ***** UPDATE PROGRAM DESCRIPTION
 *****/
public class Evaluate {

    //Class final variables for thresholds
    private static final double HIGHBLOODSUGAR = 180.0; // mg/dL
    private static final double LOWBLOODSUGAR = 70.0; // mg/dL
    private static final double NORMALFOOTTEMP = 33.0; // Celsius
    private static final double HIGHFOOTTEMP = 37.0; //// Celsius

    public static String evaluateMetrics (Metrics metrics){
        StringBuilder evaluation = new StringBuilder("\nPatient Evaluation:\n");

        // Access metrics data via getters
        double bloodSugar = metrics.getBloodSugar();
        double footTemperature = metrics.getFootTemperature();
        char ulcers = metrics.getUlcers();
        int diabeticType = metrics.getDiabeticType();

        //Evaluate bloodsugar
        if (bloodSugar > HIGHBLOODSUGAR){
            evaluation.append("-HIGH BLOOD SUGAR DETECTED. Review patient diet and medication. \n");
        } //if
        else if (bloodSugar < LOWBLOODSUGAR){
            evaluation.append("-LOW BLOOD SUGAR DETECTED. Please check with GP. \n");
        } //else if
        else{
            evaluation.append("-Blood sugar normal. \n");
        }//else


        //Evaluate footTemperature
        if (footTemperature > HIGHFOOTTEMP){
            evaluation.append("-ELEVATED FOOT TEMPERATURE. Risk of infection please check with GP. \n");
        } //if
        else if (footTemperature < NORMALFOOTTEMP){
            evaluation.append("-LOW FOOT TEMPERATURE. Possible circulation issues, please check with GP. \n");
        } //else if
        else{
            evaluation.append("-Foot temperature normal. \n");
        }//else

        //Evaluate ulcers
        if (ulcers == 'Y' || ulcers == 'y'){
            evaluation.append("-ULCERS REPORTED, Please check with GP as matter of urgency. \n");
        }
        else{
            evaluation.append("-No ulcers reported.\n");
        }

        //DiabeticTypeChecks
        if (diabeticType == 1){
            evaluation.append("-TYPE 1 DIABETIC. Ensure insulin usage properly managed.\n");
        }//if
        else if( diabeticType == 2){
            evaluation.append("-TYPE 2 DIABETIC. Focus on diet and exercise levels and continue to monitor.\n");
        }//else if
        else{
            evaluation.append("-UNKNOWN TYPE PROVIDED (" + diabeticType + "), please validate input.\n");
        }//else

        evaluation.append("\n=================================================================================\n");
        evaluation.append("                            END OF REPORT                                          \n");
        evaluation.append("=================================================================================");

        return evaluation.toString();

    }//evaluateMetrics



}//class
