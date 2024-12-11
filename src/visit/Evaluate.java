package visit;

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

    private static final String NEW_LINE="nl_";
    public static String evaluateMetrics (Visit visit){
        StringBuilder evaluation = new StringBuilder("Patient Evaluation: ");

        // Access metrics data via getters
        double bloodSugar = visit.getBloodSugar();
        double footTemperature = visit.getFootTemperature();
        char ulcers = visit.getUlcers();
        int diabeticType = visit.getDiabeticType();

        //Evaluate bloodsugar
        evaluation.append(NEW_LINE);
        if (bloodSugar > HIGHBLOODSUGAR){
            evaluation.append("-HIGH BLOOD SUGAR DETECTED. Review patient diet and medication.");
        } //if
        else if (bloodSugar < LOWBLOODSUGAR){
            evaluation.append("-LOW BLOOD SUGAR DETECTED. Please check with GP.");
        } //else if
        else{
            evaluation.append("-Blood sugar normal. \n");
        }//else

        //Evaluate footTemperature
        evaluation.append(NEW_LINE);
        if (footTemperature > HIGHFOOTTEMP){
            evaluation.append("-ELEVATED FOOT TEMPERATURE. Risk of infection please check with GP. ");
        } //if
        else if (footTemperature < NORMALFOOTTEMP){
            evaluation.append("-LOW FOOT TEMPERATURE. Possible circulation issues, please check with GP. ");
        } //else if
        else{
            evaluation.append("-Foot temperature normal. ");
        }//else

        //Evaluate ulcers
        evaluation.append(NEW_LINE);
        if (ulcers == 'Y' || ulcers == 'y'){
            evaluation.append("-ULCERS REPORTED, Please check with GP as matter of urgency. ");
        }
        else{
            evaluation.append("-No ulcers reported.");
        }

        //DiabeticTypeChecks
        evaluation.append(NEW_LINE);
        if (diabeticType == 1){
            evaluation.append("-TYPE 1 DIABETIC. Ensure insulin usage properly managed.");
        }//if
        else if( diabeticType == 2){
            evaluation.append("-TYPE 2 DIABETIC. Focus on diet and exercise levels and continue to monitor.");
        }//else if
        else{
            evaluation.append("-UNKNOWN TYPE PROVIDED (" + diabeticType + "), please validate input.");
        }//else

//        evaluation.append("\n=================================================================================\n");
//        evaluation.append("                            END OF REPORT                                          \n");
//        evaluation.append("=================================================================================");

        return evaluation.toString();

    }//evaluateMetrics



}//class
