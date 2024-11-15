package DiabetesSelfChecker;

/****
 ***** Created by pcurr on 15/11/2024
 ***** UPDATE PROGRAM DESCRIPTION
 *****/

public class Doctor extends User{
    String practice;
    String patientName;
    int patientAge;
    double bloodSugar;
    double footTemperature;
    char ulcers;
    int diabeticType;

    Doctor (String doctorName, String doctorID) {
        userType = "Patient";
        userName = doctorName;
        userID= doctorID;
    }

    void askMetrics(){
        System.out.println();
        System.out.println("=======================================");
        System.out.println("DOCTOR SPECIFIC QUESTIONS: ");;
        practice = Prompt.getText("Please input your practice: ");
        patientName = Prompt.getText("Please input patient name: ");
        patientAge = Prompt.getInt("Please input patient age: ");
        bloodSugar = Prompt.getDouble("Please enter patient's blood glucose level: ");
        footTemperature = Prompt.getDouble("Please enter patient's foot temperature (celsius): ");
        ulcers = Prompt.getChar("Does patient have ulcers? (Y/N): ");
        diabeticType = Prompt.getInt("Is patient type 1 or type 2 diabetic? (please enter 1 or 2): ");
    }

    void printMetrics(){
        System.out.println();
        System.out.println("=======================================");
        System.out.println("DOCTOR ID: " + userID);
        System.out.println("DOCTOR NAME: " + userName);
        System.out.println("DOCTOR PRACTICE: " + practice);
        System.out.println("--------------------------------------");
        System.out.println("PATIENT NAME: " + patientName);
        System.out.println("PATIENT AGE: " + patientAge);
        System.out.println("BLOOD GLUCOSE: " + bloodSugar + "mg/dL");
        System.out.println("FOOT TEMPERATURE: " + footTemperature + " celsius");
        System.out.println("PATIENT ULCERS?: " + ulcers);
        System.out.println("PATIENT DIABETIC TYPE: " + diabeticType);
    }

    void evaluateMetrics(){
        //LOGIC NEEDED
    }

    void recommendTreatment(){
        //LOGIC NEEDED
    }
}//class
