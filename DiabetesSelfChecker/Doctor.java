package DiabetesSelfChecker;

/****
 ***** Created by pcurr on 15/11/2024
 ***** UPDATE PROGRAM DESCRIPTION
 *****/

public class Doctor extends User{
    String practice; String patientName;
    private Metrics metrics = new Metrics();

    Doctor (String doctorName, String doctorID) {
        userType = "Doctor";
        userName = doctorName;
        userID= doctorID;
    }

    void askMetrics(){
        System.out.println("---------------------------------------------------------------------------------");
        System.out.println("Doctor Specific Questions: ");;
        System.out.println();
        practice = Prompt.getText("-Please input your practice: ");
        patientName = Prompt.getText("-Please provide patient name: ");
        metrics.collectMetrics(patientName);
    }

//    protected String getPatientName(){
//        return patientName;
//    }//

    void printMetrics(){
        System.out.println("---------------------------------------------------------------------------------");
        System.out.println("-Doctor ID: " + userID);
        System.out.println("-Doctor Name: " + userName);
        System.out.println("-Doctor Practice: " + practice);
        metrics.printMetrics();
    }

    void evaluateMetrics(){
        String evaluation = Evaluate.evaluateMetrics(metrics);
        System.out.println(evaluation);
    }

    void recommendTreatment(){
        //LOGIC NEEDED
    }
}//class
