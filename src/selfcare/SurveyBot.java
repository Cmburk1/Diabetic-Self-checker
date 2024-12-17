/****
 ***** Created by Eduardo González Jaimes on 11/25/24
 ***** Class for managing the survey bot.
 ***** This class is responsible for collecting user responses to a survey
 ***** and generating recommendations from the bot based on the responses.
 ****/

package selfcare;

import bot.Bot;
import common.Prompt;
import data.Config;
import data.Data;

public class SurveyBot
{
   // Declare variables to store user responses
   private final String[][] questions = new String[14][4];
   private final char[] answers = new char[14];

   /**
    * Constructor for the SurveyBot class.
    * This method collects user responses to a survey and stores them in variables.
    */
   public SurveyBot()
   {
      // Call the createQuestions method to create the survey questions
      createQuestions();

      // Call the getResponses method to collect user responses
      getResponses();
   }//SurveyBot

   /**
    * Method to create the survey questions.
    */
   private void createQuestions()
   {
      // Create the survey questions and response options. Each question has three response options (a, b, c).
      // First column is the question, second column is option a, third column is b, and fourth column is c.
      // This first approach has the questions hardcoded, but they could be read from a file or database.

      questions[0][0] = "Are your blood glucose levels regularly monitored, and do you know your HbA1c results?";
      questions[0][1] = "a) Yes, I monitor regularly and know my results.";
      questions[0][2] = "b) Yes, but I’m unsure about my HbA1c results.";
      questions[0][3] = "c) No, I don’t monitor regularly or know my HbA1c.";

      questions[1][0] = "Do you have your blood pressure and cholesterol levels checked at least once a year?";
      questions[1][1] = "a) Yes, both are checked annually.";
      questions[1][2] = "b) Only one is checked annually.";
      questions[1][3] = "c) No, I don’t have regular checks.";

      questions[2][0] = "Are you maintaining a healthy weight, and have you received dietary advice tailored to your " +
              "needs?";
      questions[2][1] = "a) Yes, I maintain a healthy weight and have received advice.";
      questions[2][2] = "b) I’ve received advice but struggle to maintain a healthy weight.";
      questions[2][3] = "c) No, I haven’t received advice or support.";

      questions[3][0] = "Do you inspect your feet daily for signs of sores, blisters, or other abnormalities?";
      questions[3][1] = "a) Yes, I check daily.";
      questions[3][2] = "b) Sometimes, but not regularly.";
      questions[3][3] = "c) No, I rarely or never check.";

      questions[4][0] = "Have you had an annual foot check, and were you informed about your foot risk status?";
      questions[4][1] = "a) Yes, I had a check, and my risk status was explained.";
      questions[4][2] = "b) I had a check, but my risk status wasn’t explained.";
      questions[4][3] = "c) No, I haven’t had an annual foot check.";

      questions[5][0] = "Are your shoes and socks comfortable and properly fitting to prevent ulcers or blisters?";
      questions[5][1] = "a) Yes, my footwear fits well.";
      questions[5][2] = "b) Sometimes they are uncomfortable or cause issues.";
      questions[5][3] = "c) No, I often have problems with my footwear.";

      questions[6][0] = "Have you had your eyes screened for diabetic retinopathy in the past year?";
      questions[6][1] = "a) Yes, within the past year.";
      questions[6][2] = "b) No, it’s been more than a year.";
      questions[6][3] = "c) No, I’ve never had an eye screening.";

      questions[7][0] = "Do you regularly monitor your kidney function through blood and urine tests?";
      questions[7][1] = "a) Yes, I do both tests annually.";
      questions[7][2] = "b) Only one of the tests is done regularly.";
      questions[7][3] = "c) No, I haven’t had these tests done.";

      questions[8][0] = "Do you feel supported in managing the emotional challenges of living with diabetes?";
      questions[8][1] = "a) Yes, I have adequate support.";
      questions[8][2] = "b) Somewhat, but I need more support.";
      questions[8][3] = "c) No, I don’t feel supported.";

      questions[9][0] = "Have you experienced any symptoms of depression, anxiety, or diabetes-related stress?";
      questions[9][1] = "a) No, I haven’t experienced these symptoms.";
      questions[9][2] = "b) Yes, but I’m managing them.";
      questions[9][3] = "c) Yes, and I need help addressing them.";

      questions[10][0] = "Do you smoke, and have you been offered support to quit if needed?";
      questions[10][1] = "a) No, I don’t smoke.";
      questions[10][2] = "b) Yes, I smoke but have received support to quit.";
      questions[10][3] = "c) Yes, I smoke and haven’t been offered support.";

      questions[11][0] = "Are you aware of the steps to take if you catch the flu, and have you received your flu " +
              "vaccination?";
      questions[11][1] = "a) Yes, I’m aware and have been vaccinated.";
      questions[11][2] = "b) I know the steps but haven’t been vaccinated.";
      questions[11][3] = "c) No, I’m unaware of the steps and haven’t been vaccinated.";

      questions[12][0] = "Have you attended a diabetes education course to improve self-management skills?";
      questions[12][1] = "a) Yes, I’ve attended a course.";
      questions[12][2] = "b) No, but I’ve been offered a course.";
      questions[12][3] = "c) No, I haven’t been offered or attended a course.";

      questions[13][0] = "Do you have access to specialists like podiatrists, dietitians, or diabetes nurses when " +
              "needed?";
      questions[13][1] = "a) Yes, I can easily access them.";
      questions[13][2] = "b) I have some access but face challenges.";
      questions[13][3] = "c) No, I don’t have access to specialists.";
   }//createQuestions

   /**
    * Method to collect user responses to the survey questions.
    */
   private void getResponses()
   {
      // Declare a prompt message for the user
      String promptMessage = "Please enter the letter corresponding to your response (a, b, or c): ";

      // Loop through each question and prompt the user for a response
      for (int i = 0; i < questions.length; i++)
      {
         // Display the question and response options
         System.out.println("\n" + (i + 1) + "/" + questions.length + " - " + questions[i][0]);
         System.out.println(questions[i][1]);
         System.out.println(questions[i][2]);
         System.out.println(questions[i][3]);

         // Get the user response and store it in the answers array (parallel to the questions)
         answers[i] = Prompt.getChar(promptMessage);

         // Validate the user response to ensure it is 'a', 'b', or 'c'
         while (answers[i] != 'a' && answers[i] != 'b' && answers[i] != 'c')
         {
            // Display an error message and prompt the user again for a valid response
            Prompt.showApplicationMessage("Not a valid answer, please try again.\n");
            answers[i] = Prompt.getChar(promptMessage);
         }//while
      }//for
   }//getResponses

   /**
    * Method to create a prompt for the bot based on the survey results.
    *
    * @return - the prompt for the bot to generate recommendations
    */
   private String createPrompt()
   {
      // Create a StringBuilder to store the data string
      StringBuilder data = new StringBuilder();

      // Append the questions and user responses to the data string
      for (int i = 0; i < questions.length; i++)
      {
         // Append the question number and the user response to the data string
         data.append(questions[i][0]).append(": ").append(questions[i][answers[i] - 'a' + 1]).append("\n");
      }//for

      return "\nBased in the given document and this result of the survey:\n" + data + "\nGive some recommendations " +
              "to the user. Please don't mention about 'the paper', change references for the document title." +
              "For each subject, give me the title between ***** and #####. If the line of the response pass " +
              "more than 300 characters, add ===== to indicate that needs a new line and this way I can format it.\n";
   }//createPrompt

   /**
    * Method to display the survey results and generate recommendations from the bot.
    */
   public void outputResults()
   {
      // Create a prompt for the bot based on the survey results
      String prompt = createPrompt();

      // Get the PDF identifier from the data file
      String pdfIdentifier = Data.getData(Config.getDataFile(), "pdfIdentifierSurvey");

      // Create a new Bot object with the PDF identifier and prompt
      Bot chat = new Bot(pdfIdentifier, prompt);

      // Get the bot's response
      String response = chat.getResponse();

      // Replace placeholders in the response with color codes and new lines for formatting
      response = response.replace("*****", "\033[36m")
              .replace("#####", "\033[0m")
              .replace("=====", "\n");

      // Display the bot's response to the user
      System.out.println(response);
   }//outputResults
}//class
