package DiabetesSelfChecker;

/****
 ***** Created by pcurr on 15/11/2024
 ***** Patient Subclass of User Super
 *****/

public class Patient extends User {

    //create metrics Object
    private Metrics metrics = new Metrics();
    private String patientName;

    Patient(String patientName, String patientID) {
        userType = "Patient";
        userName = patientName;
        userID = patientID;
    }

//    protected String getPatientName(){
//        return patientName;
//    }//

    void askMetrics(){
        System.out.println("---------------------------------------------------------------------------------");
        System.out.println("Patient Specific Questions: ");;
        System.out.println();
        metrics.collectMetrics(patientName);
    }


    void evaluateMetrics(){
        String evaluation = Evaluate.evaluateMetrics(metrics);
        System.out.println(evaluation);
    }

    void printMetrics(){
        System.out.println();
        metrics.printMetrics();
    }
    void recommendTreatment(){
        //LOGIC NEEDED
    }

}//class
