import java.util.Scanner;

/*****
 ****** Created by Mark Lavery on 02/12/2024
 ****** Update Programme Description
 ******/


public class Survey1 {

    Scanner keyboard = new Scanner(System.in);

    //Survey string variables

    private String bloodGlucose, bloodPressure, weightManagement;
    private String symptomPee, symptomThirst, symptomHungry;
    private String feetTemp, feetUlcer, feetSeeingSomeone, feetSensation;
    private String visionBlurred, visionAcuity;
    private String smokingStatus, fluVaccination;


//Survey Question method with data entry

     protected Survey1() {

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
        weightManagement = keyboard.nextLine();

        while (!(weightManagement.equalsIgnoreCase("a") || weightManagement.equalsIgnoreCase("b") || weightManagement.equalsIgnoreCase("c"))) {
            System.out.println("Sorry, this was an incompatible input. Please select an option from the available list:");
            System.out.println("a) I feel I'm likely overweight");
            System.out.println("b) I feel I'm likely an average weight");
            System.out.println("c) I feel I'm underweight");
            weightManagement = keyboard.nextLine();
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
        }//while loop for data validation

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
        }//while loop for data validation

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
        }//while loop for data validation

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

    
         public void outputResults() {

            // Question 1: Blood Glucose
             System.out.println("1: Blood Glucose");
             if (bloodGlucose.equalsIgnoreCase("a")) {
                 System.out.println("Blood sugar is usually greater than 10mmol/L");
             } else if (bloodGlucose.equalsIgnoreCase("b")) {
                 System.out.println("Blood sugar is between 4-10mmol/L");
             } else if (bloodGlucose.equalsIgnoreCase("c")) {
                 System.out.println("Blood sugar is less than 4mmol/L");
             }

             // Question 2: Urination
             System.out.println("2: Urination");
             if (symptomPee.equalsIgnoreCase("a")) {
                 System.out.println("You have answered you are urinating more regularly.");
             } else if (symptomPee.equalsIgnoreCase("b")) {
                 System.out.println("You have answered you have no change in urination.");
             } else if (symptomPee.equalsIgnoreCase("c")) {
                 System.out.println("You have answered you are urinating less regularly.");
             }

             // Question 3: Hunger
             System.out.println("3: Hunger");
             if (symptomHungry.equalsIgnoreCase("a")) {
                 System.out.println("You have answered you are constantly hungry.");
             } else if (symptomHungry.equalsIgnoreCase("b")) {
                 System.out.println("You have answered you have no change in appetite.");
             } else if (symptomHungry.equalsIgnoreCase("c")) {
                 System.out.println("You have answered your appetite has reduced.");
             }

             // Question 4: Thirst
             System.out.println("4: Thirst");
             if (symptomThirst.equalsIgnoreCase("a")) {
                 System.out.println("You have answered you are constantly thirsty.");
             } else if (symptomThirst.equalsIgnoreCase("b")) {
                 System.out.println("You have answered you have had no change in your thirst.");
             } else if (symptomThirst.equalsIgnoreCase("c")) {
                 System.out.println("You have answered you are drinking less than usual.");
             }

             // Question 5: Smoking Status
             System.out.println("5: Smoking Status");
             if (smokingStatus.equalsIgnoreCase("a")) {
                 System.out.println("You smoke tobacco products.");
             } else if (smokingStatus.equalsIgnoreCase("b")) {
                 System.out.println("You do not smoke tobacco products.");
             }

             // Question 6: Weight Management
             System.out.println("6: Weight Management");
             if (weightManagement.equalsIgnoreCase("a")) {
                 System.out.println("You feel you are likely overweight.");
             } else if (weightManagement.equalsIgnoreCase("b")) {
                 System.out.println("You feel you are likely an average weight.");
             } else if (weightManagement.equalsIgnoreCase("c")) {
                 System.out.println("You feel you are underweight.");
             }

             // Question 7: Flu Vaccination
             System.out.println("7: Flu Vaccination");
             if (fluVaccination.equalsIgnoreCase("a")) {
                 System.out.println("You get your flu vaccination each year.");
             } else if (fluVaccination.equalsIgnoreCase("b")) {
                 System.out.println("You do not get your yearly flu vaccination.");
             }

             // Question 8: Foot Temperature
             System.out.println("8: Foot Temperature");
             if (feetTemp.equalsIgnoreCase("a")) {
                 System.out.println("Your feet are usually warm.");
             } else if (feetTemp.equalsIgnoreCase("b")) {
                 System.out.println("Your feet are usually cold.");
             }

             // Question 9: Foot Ulcers
             System.out.println("9: Foot Ulcers");
             if (feetUlcer.equalsIgnoreCase("a")) {
                 System.out.println("You have no ulcers on your feet.");
             } else if (feetUlcer.equalsIgnoreCase("b")) {
                 System.out.println("You have an active ulcer on your feet.");
                 // Additional question if the user has an ulcer
                 if (feetSeeingSomeone.equalsIgnoreCase("a")) {
                     System.out.println("You are seeing a health professional regarding your ulcer.");
                 } else if (feetSeeingSomeone.equalsIgnoreCase("b")) {
                     System.out.println("You are not seeing a health professional regarding your ulcer.");
                 }
             }

             // Question 10: Foot Sensation
             System.out.println("10: Foot Sensation");
             if (feetSensation.equalsIgnoreCase("a")) {
                 System.out.println("You have numbness or tingling in your feet.");
             } else if (feetSensation.equalsIgnoreCase("b")) {
                 System.out.println("You have no change in the sensation of your feet.");
             }

             // Question 11: Blurred Vision
             System.out.println("11: Blurred Vision");
             if (visionBlurred.equalsIgnoreCase("a")) {
                 System.out.println("Your vision is blurred.");
             } else if (visionBlurred.equalsIgnoreCase("b")) {
                 System.out.println("Your vision is not blurred.");
             }

             // Question 12: Visual Acuity
             System.out.println("12: Visual Acuity");
             if (visionAcuity.equalsIgnoreCase("a")) {
                 System.out.println("Your visual acuity has decreased.");
             } else if (visionAcuity.equalsIgnoreCase("b")) {
                 System.out.println("Your visual acuity has not changed.");
             }

             // Question 13: Blood Pressure
             System.out.println("13: Blood Pressure");
             if (bloodPressure.equalsIgnoreCase("a")) {
                 System.out.println("Your blood pressure is greater than 140mmHg.");
             } else if (bloodPressure.equalsIgnoreCase("b")) {
                 System.out.println("Your blood pressure is less than 140mmHg.");
             } else if (bloodPressure.equalsIgnoreCase("c")) {
                 System.out.println("You are unsure of your blood pressure.");
             }
         }//Could maybe be output for Healthcare professional if that wanted to get the information

    protected void SelfCare(){
        // Question 1: Blood Glucose
        System.out.println("1: Blood Glucose");
        if (bloodGlucose.equalsIgnoreCase("a")) {
            System.out.println("As your Blood sugar is usually greater than 10mmol/L, You should contact your healthcare provider to have your diabetes reviewed");
        } else if (bloodGlucose.equalsIgnoreCase("b")) {
            System.out.println("As your blood Blood sugar is usually between 4-10mmol/L, You are managing your diabetes well, you should keep doing this");
        } else if (bloodGlucose.equalsIgnoreCase("c")) {
            System.out.println("As your blood Sugar is usually less than 4mmol/L, You is a little low, you should contact your healthcare provider to have your diabetes reviewed");
        }

        // Question 2: Urination
        System.out.println("2: Urination");
        if (symptomPee.equalsIgnoreCase("a")) {
            System.out.println("You have answered you are urinating more regularly, this may indicate your  diabetes needs reviewed, please contact your healthcare provider");
        } else if (symptomPee.equalsIgnoreCase("b")) {
            System.out.println("You have answered you have no change in urination, this is good, no further action needed");
        } else if (symptomPee.equalsIgnoreCase("c")) {
            System.out.println("You have answered you are urinating less regularly, this may indicate you are not drinking enough or that your kidneys are not working properly, please contact your healthcare provider");
        }

        // Question 3: Hunger
        System.out.println("3: Hunger");
        if (symptomHungry.equalsIgnoreCase("a")) {
            System.out.println("You have answered you are constantly hungry, This many indicate your diabetes needs reviewed, please contact your healthcare provider");
        } else if (symptomHungry.equalsIgnoreCase("b")) {
            System.out.println("You have answered you have no change in appetite, This is good, no further action needed");
        } else if (symptomHungry.equalsIgnoreCase("c")) {
            System.out.println("You have answered your appetite has reduced, Please monitor this and if your need futher advice, please contact your healthcare provider");
        }

        // Question 4: Thirst
        System.out.println("4: Thirst");
        if (symptomThirst.equalsIgnoreCase("a")) {
            System.out.println("You have answered you are constantly thirsty, This may indicate your diabetes needs reviewed, please contact your healthcare provider");
        } else if (symptomThirst.equalsIgnoreCase("b")) {
            System.out.println("You have answered you have had no change in your thirst, This is good, take no further action");
        } else if (symptomThirst.equalsIgnoreCase("c")) {
            System.out.println("You have answered you are drinking less than usual, you need to keep yourself hydrated, please increase your fluid intake");
        }

        // Question 5: Smoking Status
        System.out.println("5: Smoking Status");
        if (smokingStatus.equalsIgnoreCase("a")) {
            System.out.println("You indicated that your smoke, smoking while having diabetes increases your risk of heartattacks and strokes, Please consider stopping");
        }

        // Question 6: Weight Management
        System.out.println("6: Weight Management");
        if (weightManagement.equalsIgnoreCase("a")) {
            System.out.println("You feel you are likely overweight, Please consider weightloss actions like increasing daily exercise and reduction in food intake");
        } else if (weightManagement.equalsIgnoreCase("b")) {
            System.out.println("You feel you are likely an average weight, This is good, please keep this up");
        } else if (weightManagement.equalsIgnoreCase("c")) {
            System.out.println("You feel you are underweight, If you have been losing weight, this indicates you need reviewed, please contact your healthcare provider");
        }

        // Question 7: Flu Vaccination
        System.out.println("7: Flu Vaccination");
        if (fluVaccination.equalsIgnoreCase("a")) {
            System.out.println("You get your flu vaccination each year, This is good, please keep doing this");
        } else if (fluVaccination.equalsIgnoreCase("b")) {
            System.out.println("You do not get your yearly flu vaccination, Catching flu while having diabetes can put your at greater risk of complications please consider the flu vaccine");
        }

        // Question 8: Foot Temperature
        System.out.println("8: Foot Temperature");
        if (feetTemp.equalsIgnoreCase("a")) {
            System.out.println("Your feet are usually warm, this is good indication you are not suffering from some complications of diabetes");
        } else if (feetTemp.equalsIgnoreCase("b")) {
            System.out.println("Your feet are usually cold, this may indicate your need a foot check with your healthcare provider");
        }

        // Question 9: Foot Ulcers
        System.out.println("9: Foot Ulcers");
        if (feetUlcer.equalsIgnoreCase("a")) {
            System.out.println("You have no ulcers on your feet, this is good");
        } else if (feetUlcer.equalsIgnoreCase("b")) {
            System.out.println("You have an active ulcer on your feet, This could be urgent, please contact your healthcare provider for review");
            // Additional question if the user has an ulcer
            if (feetSeeingSomeone.equalsIgnoreCase("a")) {
                System.out.println("You are seeing a health professional regarding your ulcer, If they are not aware of this ulcer, please contact them");
            }//
        }

        // Question 10: Foot Sensation
        System.out.println("10: Foot Sensation");
        if (feetSensation.equalsIgnoreCase("a")) {
            System.out.println("You have numbness or tingling in your feet, this could indicate nerve damage, please contact your healthcare provider for advice");
        } else if (feetSensation.equalsIgnoreCase("b")) {
            System.out.println("You have no change in the sensation of your feet, this means you are not suffering from complications of diabetes");
        }

        // Question 11: Blurred Vision
        System.out.println("11: Blurred Vision");
        if (visionBlurred.equalsIgnoreCase("a")) {
            System.out.println("Your vision is blurred, This means your vision needs reviewed for, please contact your healthcare provider for advice");
        } else if (visionBlurred.equalsIgnoreCase("b")) {
            System.out.println("Your vision is not blurred, this is good, please keep monitoring your diabetes");
        }

        // Question 12: Visual Acuity
        System.out.println("12: Visual Acuity");
        if (visionAcuity.equalsIgnoreCase("a")) {
            System.out.println("Your visual acuity has decreased, this may indicate damage related to diabetes, you should contact your healthcare provider");
        } else if (visionAcuity.equalsIgnoreCase("b")) {
            System.out.println("Your visual acuity has not changed, this is good, please keep monitoring your diabetes");
        }

        // Question 13: Blood Pressure
        System.out.println("13: Blood Pressure");
        if (bloodPressure.equalsIgnoreCase("a")) {
            System.out.println("Your blood pressure is greater than 140mmHg, This is a little high, please contact your healthcare provider");
        } else if (bloodPressure.equalsIgnoreCase("b")) {
            System.out.println("Your blood pressure is less than 140mmHg, this is textbook, Please continue this, keep your salt intake low, exercise regularly and do not smoke");
        } else if (bloodPressure.equalsIgnoreCase("c")) {
            System.out.println("You are unsure of your blood pressure, this is okay, but please consider getting your blood pressure checked on a regular basis");
        }
    }//Output for user

        public static void main (String[]args){

            new Survey1();

        }//main
    }//Class
