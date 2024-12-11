package selfcare;

import bot.Bot;
import data.Config;
import data.Data;

import java.util.Scanner;

/****
 ***** Created by Eduardo González Jaimes on 11/25/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class SurveyBot
{
   private String glucoseMonitoring, bloodPressureCheck, weightManagement;
   private String footCheck, footRiskInfo, footwearComfort;
   private String eyeScreening, kidneyTests;
   private String emotionalSupport, mentalHealth;
   private String smokingStatus, fluVaccination;
   private String educationCourse, specialistAccess;

   public SurveyBot()
   {
      Scanner scanner = new Scanner(System.in);

      // Display and collect responses
      System.out.println("** General Health Management **");
      System.out.println("1. Are your blood glucose levels regularly monitored, and do you know your HbA1c results?");
      System.out.println("   a) Yes, I monitor regularly and know my results.");
      System.out.println("   b) Yes, but I’m unsure about my HbA1c results.");
      System.out.println("   c) No, I don’t monitor regularly or know my HbA1c.");
      glucoseMonitoring = scanner.nextLine();

      System.out.println("2. Do you have your blood pressure and cholesterol levels checked at least once a year?");
      System.out.println("   a) Yes, both are checked annually.");
      System.out.println("   b) Only one is checked annually.");
      System.out.println("   c) No, I don’t have regular checks.");
      bloodPressureCheck = scanner.nextLine();

      System.out.println("3. Are you maintaining a healthy weight, and have you received dietary advice tailored to " +
              "your needs?");
      System.out.println("   a) Yes, I maintain a healthy weight and have received advice.");
      System.out.println("   b) I’ve received advice but struggle to maintain a healthy weight.");
      System.out.println("   c) No, I haven’t received advice or support.");
      weightManagement = scanner.nextLine();

      System.out.println("\n** Foot and Physical Care **");
      System.out.println("4. Do you inspect your feet daily for signs of sores, blisters, or other abnormalities?");
      System.out.println("   a) Yes, I check daily.");
      System.out.println("   b) Sometimes, but not regularly.");
      System.out.println("   c) No, I rarely or never check.");
      footCheck = scanner.nextLine();

      System.out.println("5. Have you had an annual foot check, and were you informed about your foot risk status?");
      System.out.println("   a) Yes, I had a check, and my risk status was explained.");
      System.out.println("   b) I had a check, but my risk status wasn’t explained.");
      System.out.println("   c) No, I haven’t had an annual foot check.");
      footRiskInfo = scanner.nextLine();

      System.out.println("6. Are your shoes and socks comfortable and properly fitting to prevent ulcers or blisters?");
      System.out.println("   a) Yes, my footwear fits well.");
      System.out.println("   b) Sometimes they are uncomfortable or cause issues.");
      System.out.println("   c) No, I often have problems with my footwear.");
      footwearComfort = scanner.nextLine();

      System.out.println("\n** Screening and Preventative Care **");
      System.out.println("7. Have you had your eyes screened for diabetic retinopathy in the past year?");
      System.out.println("   a) Yes, within the past year.");
      System.out.println("   b) No, it’s been more than a year.");
      System.out.println("   c) No, I’ve never had an eye screening.");
      eyeScreening = scanner.nextLine();

      System.out.println("8. Do you regularly monitor your kidney function through blood and urine tests?");
      System.out.println("   a) Yes, I do both tests annually.");
      System.out.println("   b) Only one of the tests is done regularly.");
      System.out.println("   c) No, I haven’t had these tests done.");
      kidneyTests = scanner.nextLine();

      System.out.println("\n** Emotional and Psychological Support **");
      System.out.println("9. Do you feel supported in managing the emotional challenges of living with diabetes?");
      System.out.println("   a) Yes, I have adequate support.");
      System.out.println("   b) Somewhat, but I need more support.");
      System.out.println("   c) No, I don’t feel supported.");
      emotionalSupport = scanner.nextLine();

      System.out.println("10. Have you experienced any symptoms of depression, anxiety, or diabetes-related stress?");
      System.out.println("   a) No, I haven’t experienced these symptoms.");
      System.out.println("   b) Yes, but I’m managing them.");
      System.out.println("   c) Yes, and I need help addressing them.");
      mentalHealth = scanner.nextLine();

      System.out.println("\n** Lifestyle and Self-Care **");
      System.out.println("11. Do you smoke, and have you been offered support to quit if needed?");
      System.out.println("   a) No, I don’t smoke.");
      System.out.println("   b) Yes, I smoke but have received support to quit.");
      System.out.println("   c) Yes, I smoke and haven’t been offered support.");
      smokingStatus = scanner.nextLine();

      System.out.println("12. Are you aware of the steps to take if you catch the flu, and have you received your flu" +
              " vaccination?");
      System.out.println("   a) Yes, I’m aware and have been vaccinated.");
      System.out.println("   b) I know the steps but haven’t been vaccinated.");
      System.out.println("   c) No, I’m unaware of the steps and haven’t been vaccinated.");
      fluVaccination = scanner.nextLine();

      System.out.println("\n** Education and Specialist Access **");
      System.out.println("13. Have you attended a diabetes education course to improve self-management skills?");
      System.out.println("   a) Yes, I’ve attended a course.");
      System.out.println("   b) No, but I’ve been offered a course.");
      System.out.println("   c) No, I haven’t been offered or attended a course.");
      educationCourse = scanner.nextLine();

      System.out.println("14. Do you have access to specialists like podiatrists, dietitians, or diabetes nurses when" +
              " needed?");
      System.out.println("   a) Yes, I can easily access them.");
      System.out.println("   b) I have some access but face challenges.");
      System.out.println("   c) No, I don’t have access to specialists.");
      specialistAccess = scanner.nextLine();

//      // Print summary of responses
//      System.out.println("\n** Survey Summary **");
//      System.out.println("Blood Glucose Monitoring: " + glucoseMonitoring);
//      System.out.println("Blood Pressure and Cholesterol Check: " + bloodPressureCheck);
//      System.out.println("Weight Management: " + weightManagement);
//      System.out.println("Daily Foot Check: " + footCheck);
//      System.out.println("Annual Foot Check: " + footRiskInfo);
//      System.out.println("Footwear Comfort: " + footwearComfort);
//      System.out.println("Eye Screening: " + eyeScreening);
//      System.out.println("Kidney Function Tests: " + kidneyTests);
//      System.out.println("Emotional Support: " + emotionalSupport);
//      System.out.println("Mental Health: " + mentalHealth);
//      System.out.println("Smoking Status: " + smokingStatus);
//      System.out.println("Flu Vaccination: " + fluVaccination);
//      System.out.println("Education Course: " + educationCourse);
//      System.out.println("Specialist Access: " + specialistAccess);
   }//constructor

   public String CreatePrompt()
   {
      String data = "Blood Glucose Monitoring: " + glucoseMonitoring +
              "\nBlood Pressure and Cholesterol Check: " + bloodPressureCheck +
              "\nWeight Management: " + weightManagement +
              "\nDaily Foot Check: " + footCheck +
              "\nAnnual Foot Check: " + footRiskInfo +
              "\nFootwear Comfort: " + footwearComfort +
              "\nEye Screening: " + eyeScreening +
              "\nKidney Function Tests: " + kidneyTests +
              "\nEmotional Support: " + emotionalSupport +
              "\nMental Health: " + mentalHealth +
              "\nSmoking Status: " + smokingStatus +
              "\nFlu Vaccination: " + fluVaccination +
              "\nEducation Course: " + educationCourse +
              "\nSpecialist Access: " + specialistAccess;

      return "Based in the given document and this info " + data + ", give some recommendations to the user" +
              "." + "Please don't mention about 'the paper', change references for the document title.";
   }

   public void outputResults(){
      String prompt = CreatePrompt();

      String pdfIdentifier = Data.getData(Config.getDataFile(), "pdfIdentifierSurvey");

      Bot chat = new Bot(pdfIdentifier, prompt);

      System.out.println(chat.getResponse());
   }

}//class
