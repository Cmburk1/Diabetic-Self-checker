package DiabetesSelfChecker;

import java.sql.SQLOutput;

/****
 ***** Created by pcurr on 15/11/2024
 ***** Patient Subclass of User Super
 *****/

public class Patient extends User {
    double bloodSugar;
    double footTemperature;
    char ulcers;
    int diabeticType, age;

    Patient(String patientName, String patientID) {
        userType = "Patient";
        userName = patientName;
        userID = patientID;
    }

    void askMetrics(){
        System.out.println();
        System.out.println("=======================================");
        System.out.println("PATIENT SPECIFIC QUESTIONS: ");
        age = Prompt.getInt("Please provide your age: ");
        bloodSugar = Prompt.getDouble("Please enter your blood glucose level: ");
        footTemperature = Prompt.getDouble("Please enter your foot temperature (celsius): ");
        ulcers = Prompt.getChar("Do you have ulcers? (Y/N): ");
        diabeticType = Prompt.getInt("Are you type 1 or type 2 diabetic? (please enter 1 or 2): ");
    }

    void printMetrics(){
        System.out.println();
        System.out.println("=======================================");
        System.out.println("PATIENT NAME: " + userName);
        System.out.println("PATIENT AGE: " + age);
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
