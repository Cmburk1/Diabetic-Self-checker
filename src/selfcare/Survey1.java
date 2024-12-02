import java.util.Scanner;

/*****
 ****** Created by Mark Lavery on 02/12/2024
 ****** Update Programme Description
 ******/


public class Survey {

    Scanner keyboard = new Scanner(System.in);

    //Survey string variables

    private String bloodGlucose, bloodPressure, weightManagment;
    private String symptomPee, symptomThirst, symptomHungry;
    private String feetTemp, feetUlcer, feetSeeingSomeone, feetSensation;
    private String visionBlurred, visionAcuity;
    private String smokingStatus, fluVaccination;


//Survey Question method with data entry

     protected Survey() {

        System.out.println("############################################################################");
        System.out.println("Hello User, you are now completing a screening survey, to complete this:");
        System.out.println("Type into the keyboard your answer and press Enter");
        System.out.println("############################################################################");
        System.out.println();
        System.out.println("\t\t***Diabetes screening question***");
        System.out.println();


        System.out.println("01/14 The normal target range for blood sugar is between 4-10 mmol/L, On a daily basis, do you?");
        System.out.println("a) Usually exceed this target");
        System.out.println("b) Usually achieve this target");
        System.out.println("c) Usually lower this this target range");
        bloodGlucose = keyboard.nextLine();

        while (!(bloodGlucose.equalsIgnoreCase("a") || bloodGlucose.equalsIgnoreCase("b") || bloodGlucose.equalsIgnoreCase("c"))) {
            System.out.println("Sorry, this was an incompatible input. Please select an option from the available list:");
            System.out.println("a) Usually exceed this target");
            System.out.println("b) Usually achieve this target");
            System.out.println("c) Usually lower this target range");
            bloodGlucose = keyboard.nextLine();
        }//while Statement for data validation

        System.out.println();
        System.out.println("***The next three questions will enquire about some symptoms of diabetes***");
        System.out.println();

        System.out.println("02/14 On a daily basis, in regards to urination, do you find?");
        System.out.println("a) Need to urinate more regularly");
        System.out.println("b) No change in urinary habit");
        System.out.println("c) Need to urinate less regulary");
        symptomPee = keyboard.nextLine();

        while (!(symptomPee.equalsIgnoreCase("a") || symptomPee.equalsIgnoreCase("b") || symptomPee.equalsIgnoreCase("c"))) {
            System.out.println("Sorry, this was an incompatible input. Please select an option from the available list:");
            System.out.println("a) Need to urinate more regularly");
            System.out.println("b) No change in urinary habit");
            System.out.println("c) Need to urinate less regularly");
            symptomPee = keyboard.nextLine();
        }//while Statement for data validation

        System.out.println("03/14 On a daily basis, in regards to eating, Do you?");
        System.out.println("a) I'm constantly hungry");
        System.out.println("b) I have no change in appetite");
        System.out.println("c) My appetite has reduced");
        symptomHungry = keyboard.nextLine();

        while (!(symptomHungry.equalsIgnoreCase("a") || symptomHungry.equalsIgnoreCase("b") || symptomHungry.equalsIgnoreCase("c"))) {
            System.out.println("Sorry, this was an incompatible input. Please select an option from the available list:");
            System.out.println("a) I'm constantly hungry");
            System.out.println("b) I have no change in appetite");
            System.out.println("c) My appetite has reduced");
            symptomHungry = keyboard.nextLine(); // Re-read input
        }//while statement for data validation

        System.out.println("04/14 On a daily basis, in regards to drinking, Are you?");
        System.out.println("a) I'm constantly thirsty");
        System.out.println("b) I have had no change in my thirst");
        System.out.println("c) I'm drinking less then usual");
        symptomThirst = keyboard.nextLine();

        while (!(symptomThirst.equalsIgnoreCase("a") || symptomThirst.equalsIgnoreCase("b") || symptomThirst.equalsIgnoreCase("c"))) {
            System.out.println("Sorry, this was an incompatible input. Please select an option from the available list:");
            System.out.println("a) I'm constantly thirsty");
            System.out.println("b) I have had no change in my thirst");
            System.out.println("c) I'm drinking less than usual");
            symptomThirst = keyboard.nextLine(); // Re-read input
        }//While loop for data validation

        System.out.println();
        System.out.println("***The next questions will be related to lifestyle***");
        System.out.println();

        System.out.println("05/14 Do you smoke tobacco products?");
        System.out.println("a) Yes");
        System.out.println("b) No");
        smokingStatus = keyboard.nextLine();

        if (smokingStatus.equalsIgnoreCase("a")) {

            String smokingQuantity;

            System.out.println("Extra Question: How much do you smoke daily?");
            System.out.println("a)More than 20");
            System.out.println("b)Between 10-20");
            System.out.println("c)Less than 10");

            smokingQuantity = keyboard.nextLine();
        }//If statement to collect quantity

        System.out.println("06/14 Regarding your weight, Do you feel you are");
        System.out.println("a) I feel I'm likely overweight");
        System.out.println("b) I feel I'm likely an average weight");
        System.out.println("c) I feel I'm underweight");
        weightManagment = keyboard.nextLine();

        while (!(weightManagment.equalsIgnoreCase("a") || weightManagment.equalsIgnoreCase("b") || weightManagment.equalsIgnoreCase("c"))) {
            System.out.println("Sorry, this was an incompatible input. Please select an option from the available list:");
            System.out.println("a) I feel I'm likely overweight");
            System.out.println("b) I feel I'm likely an average weight");
            System.out.println("c) I feel I'm underweight");
            weightManagment = keyboard.nextLine();
        }//while statement for data validation

        System.out.println("07/14 People with diabetes are encouraged to get there yearly flu vaccination, do you");
        System.out.println("a) I get my vaccine each year");
        System.out.println("b) I do not get my yearly vaccine");
        fluVaccination = keyboard.nextLine();

        while (!(fluVaccination.equalsIgnoreCase("a") || fluVaccination.equalsIgnoreCase("b"))) {
            System.out.println("Sorry, this was an incompatible input. Please select an option from the available list:");
            System.out.println("a) I get my vaccine each year");
            System.out.println("b) I do not get my yearly vaccine");
            fluVaccination = keyboard.nextLine();
        }//While loop for data validation

        System.out.println();
        System.out.println("***The following questions are screening questions regarding your feet***");
        System.out.println();

        // First question about feet temperature
        System.out.println("08/14 The temperature of my feet is usually:");
        System.out.println("a) My feet are usually warm");
        System.out.println("b) My feet are usually cold");
        feetTemp = keyboard.nextLine();

        // Data validation
        while (!(feetTemp.equalsIgnoreCase("a") || feetTemp.equalsIgnoreCase("b"))) {
            System.out.println("Sorry, this was an incompatible input. Please select an option from the available list:");
            System.out.println("a) My feet are usually warm");
            System.out.println("b) My feet are usually very cold");
            feetTemp = keyboard.nextLine();
        }

        // Second question about ulcers
        System.out.println("09/14 Diabetes can cause ulcers on your feet. There are:");
        System.out.println("a) Currently no ulcers on my feet");
        System.out.println("b) An active ulcer on my feet");
        feetUlcer = keyboard.nextLine();

        // Data validation for ulcers
        while (!(feetUlcer.equalsIgnoreCase("a") || feetUlcer.equalsIgnoreCase("b"))) {
            System.out.println("Sorry, this was an incompatible input. Please select an option from the available list:");
            System.out.println("a) Currently no ulcers on my feet");
            System.out.println("b) An active ulcer on my feet");
            feetUlcer = keyboard.nextLine();
        }

        // If the user has an ulcer, ask if they are seeing a health professional
        if (feetUlcer.equalsIgnoreCase("b")) {
            System.out.println("Extra Question: You have indicated you have an active ulcer, Are you seeing a health professional regarding this?");
            System.out.println("a) Yes");
            System.out.println("b) No");
            feetSeeingSomeone = keyboard.nextLine();

            // Data validation for professional care
            while (!(feetSeeingSomeone.equalsIgnoreCase("a") || feetSeeingSomeone.equalsIgnoreCase("b"))) {
                System.out.println("Sorry, this was an incompatible input. Please select an option from the available list:");
                System.out.println("a) Yes");
                System.out.println("b) No");
                feetSeeingSomeone = keyboard.nextLine();
            }
        }

        // Third question about foot sensation
        System.out.println("10/14 Diabetes can impact on sensation of the feet. I currently:");
        System.out.println("a) My feet are numb or I have tingling");
        System.out.println("b) I have no change in the sensation of my foot");
        feetSensation = keyboard.nextLine();

        // Data validation for foot sensation
        while (!(feetSensation.equalsIgnoreCase("a") || feetSensation.equalsIgnoreCase("b"))) {
            System.out.println("Sorry, this was an incompatible input. Please select an option from the available list:");
            System.out.println("a) My feet are numb or I have tingling");
            System.out.println("b) I have no change in the sensation of my foot");
            feetSensation = keyboard.nextLine();
        }

        // Next set of questions related to vision
        System.out.println();
        System.out.println("***These next two questions are for screening your eyes***");
        System.out.println();

        System.out.println("11/14 Diabetes can cause blurred vision, do you?");
        System.out.println("a) My vision is blurred");
        System.out.println("b) My vision is not blurred");
        visionBlurred = keyboard.nextLine();

        // Data validation for vision
        while (!(visionBlurred.equalsIgnoreCase("a") || visionBlurred.equalsIgnoreCase("b"))) {
            System.out.println("Sorry, this was an incompatible input. Please select an option from the available list:");
            System.out.println("a) My vision is blurred");
            System.out.println("b) My vision is not blurred");
            visionBlurred = keyboard.nextLine();
        }

        // Next question about visual acuity
        System.out.println("12/14 Diabetes can impact on your visual acuity. Your visual acuity has:");
        System.out.println("a) My visual acuity has decreased");
        System.out.println("b) My visual acuity has not changed");
        visionAcuity = keyboard.nextLine();

        // Data validation for visual acuity
        while (!(visionAcuity.equalsIgnoreCase("a") || visionAcuity.equalsIgnoreCase("b"))) {
            System.out.println("Sorry, this was an incompatible input. Please select an option from the available list:");
            System.out.println("a) My visual acuity has decreased");
            System.out.println("b) My visual acuity has not changed");
            visionAcuity = keyboard.nextLine();
        }

        // Final question regarding blood pressure

        System.out.println();
        System.out.println("13/14 The final question is regarding blood pressure, your blood pressure is:");
        System.out.println("a) Greater than 140mmHg");
        System.out.println("b) Less than 140mmHg");
        System.out.println("c) I’m unsure of my blood pressure");
        bloodPressure = keyboard.nextLine();

        // Data validation for blood pressure
        while (!(bloodPressure.equalsIgnoreCase("a") || bloodPressure.equalsIgnoreCase("b") || bloodPressure.equalsIgnoreCase("c"))) {
            System.out.println("Sorry, this was an incompatible input. Please select an option from the available list:");
            System.out.println("a) Greater than 140mmHg");
            System.out.println("b) Less than 140mmHg");
            System.out.println("c) I’m unsure of my blood pressure");
            bloodPressure = keyboard.nextLine();
        }//while data validation

    }//Survey Method

        public static void main (String[]args){

            new Survey();








        }//main
    }//Class
