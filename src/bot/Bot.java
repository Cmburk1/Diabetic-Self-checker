/****
 ***** Created by Eduardo González Jaimes on 11/11/24
 ***** Class to interact with the AI bot (Gemini API).
 ***** The bot class sends a request to the AI with a prompt and a PDF file.
 ***** The code in https://github.com/AbiramiSukumaran/GeminiFunctionCalling was taken as a reference.
 ****/

package bot;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import common.Helper;
import common.Prompt;
import data.Config;
import okhttp3.*;
import data.Data;

import java.io.File;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import static data.Write.replaceLine;

public class Bot
{
   // Declare the time unit constant for the connection timeout in minutes
   final TimeUnit TIME_UNIT = TimeUnit.MINUTES;

   // Create an OkHttpClient object with a 5 minutes timeout (enough time for the AI to process the request)
   OkHttpClient client = new OkHttpClient.Builder()
           .connectTimeout(5, TIME_UNIT)
           .writeTimeout(5, TIME_UNIT)
           .readTimeout(5, TIME_UNIT)
           .build();

   // Get the bot URL, PDF URL, and API key from the configuration file
   static String botUrl = Data.getData(Config.getDataFile(), "url");
   static String pdfUrl = Data.getData(Config.getDataFile(), "pdfUrl");
   static String apiKey = Data.getData(Config.getDataFile(), "apiKey");
   static String pdfUploadUrl = Data.getData(Config.getDataFile(), "uploadPdfUrl");
   String prompt, pdfUri;

   // Default constructor
   public Bot()
   {
   }//Bot

   // Constructor with parameters
   public Bot(String pdfIdentifier, String prompt)
   {
      this.pdfUri = pdfUrl + pdfIdentifier;
      this.prompt = prompt;
   }//Bot

   /**
    * Method to get the response from the AI
    *
    * @return - the response from the AI
    */
   public String getResponse()
   {
      // Set the media type to JSON (used for the request body)
      MediaType mediaType = MediaType.parse("application/json");

      // Create a map for the file data part (reference to the PDF file that will be used for the response)
      Map<String, Object> fileDataPart = getDataPart();

      // Create a map for the prompt part (text prompt for the AI)
      Map<String, Object> promptPart = getPromptPart();

      // Create a map for the content (parts of the request body: prompt and file data)
      Map<String, Object> content = new HashMap<>();
      content.put("parts", new Object[]{
              promptPart,
              fileDataPart
      });

      // Create a map for the request body adding the content (prompt and file data)
      Map<String, Object> requestBodyMap = new HashMap<>();
      requestBodyMap.put("contents", new Object[]{content});

      // Convert the request body map to JSON(String) using the Gson library
      String json = new Gson().toJson(requestBodyMap);

      // Create a request body with the JSON data
      RequestBody body = RequestBody.create(json, mediaType);

      // Create a request with the bot URL, API key, and request body
      // The request is a POST request with the JSON data and adding a header for the content type
      System.out.println("url: " + botUrl + apiKey);
      Request request = new Request.Builder().url(botUrl + apiKey)
              .post(body)
              .addHeader("Content-Type", "application/json")
              .build();

      // Display a message indicating the request is being processed (user wait message)
      Prompt.showApplicationMessage("Please wait a few seconds for the response of the AI.");
      Prompt.showApplicationMessage("Processing...");

      // Return the response from the AI
      return executeRequest(request);
   }//getResponse

   public static void updateFile()
   {
      // Declare variables
      boolean replacePdfIdentifier, replaceExpirationDate;

      // Get the expiration date for the PDF file from the configuration file
      String expirationDayInString = Data.getData(Config.getDataFile(), "expirationDate");

      // Check if the expiration date is not null
      if (expirationDayInString != null)
      {
         // Get the current date
         Date today = Helper.getCurrentDate();

         // Transform the expiration date from string to date
         Date expirationDay = Helper.dateFromString(expirationDayInString, "yyyy-MM-dd");

         // Check if the expiration date is greater or equal to the current date
         if (expirationDay != null && expirationDay.compareTo(today) >= 0)
         {
            // Display message
            Prompt.showApplicationMessage("The PDF document has not expired. No need to upload a new file.\n\n");
         }//if
         else
         {
            // Display message
            Prompt.showApplicationMessage("The document has expired");

            // Due to the expiration of the document, upload a new file
            String[] result = uploadApiFile("data/diabetes_state.pdf", "diabetes_state.pdf");

            // Check if the file was uploaded successfully, in that case, update the data file
            if (result != null)
            {
               // Display message
               Prompt.showApplicationMessage("File uploaded successfully");

               // Replace the PDF identifier and expiration date in the data file
               replacePdfIdentifier = replaceLine(Config.getDataFile(), "pdfIdentifierSurvey:",
                       "pdfIdentifierSurvey:" + result[0]);
               replaceExpirationDate = replaceLine(Config.getDataFile(), "expirationDate:",
                       "expirationDate:" + result[1]);

               // Check if the data was updated successfully
               if (replacePdfIdentifier && replaceExpirationDate)
               {
                  Prompt.showApplicationMessage("Data updated successfully");
               }//if
               else
               {
                  // Display message
                  Prompt.showApplicationMessage("Error updating data");
               }//else
            }//if
            else
            {
               // Display message
               Prompt.showApplicationMessage("Error uploading file");
            }//else

         }//else
      }//if
      else
      {
         Prompt.showApplicationMessage("The expiration date was not found");
      }//else
   }//updateFile

   /**
    * Method to check the upload of a PDF file.
    * In case of need, upload a new file and update the data file with the new PDF identifier and expiration date
    *
    * @param filePath    - the path of the PDF file to upload
    * @param displayName - the display name of the PDF file
    * @return - the identifier of the uploaded file
    */
   public static String[] uploadApiFile(String filePath, String displayName)
   {
      String[] result = new String[2];

      String response = uploadFile(filePath, displayName);

      if (response == null)
      {
         return null;
      }

      // Look for the "files/" substring in the JSON
      String key = "files/";
      int startIndex = response.indexOf(key) + key.length(); // Start after "files/"
      int endIndex = response.indexOf("\"", startIndex); // End at the next quotation mark

      // Extract the identifier
      result[0] = response.substring(startIndex, endIndex);

      key = "\"expirationTime\": \"";
      startIndex = response.indexOf(key) + key.length(); // Start after "files/"
      endIndex = response.indexOf("T", startIndex); // End at the next quotation mark
      result[1] = response.substring(startIndex, endIndex);
      return result;
   }//checkUploadForPDFFile

   /**
    * Method to upload a file to the Google API
    *
    * @param filePath    - the path of the file to upload
    * @param displayName - the display name of the file
    * @return - the response from the API
    */
   private static String uploadFile(String filePath, String displayName)
   {
      // Declare variable
      String PDF_MIME_TYPE = "application/pdf";

      // Create an OkHttpClient object
      OkHttpClient client = new OkHttpClient();

      // Create a file object from the file path
      File file = new File(filePath);

      // Get the size of the file. It is necessary for the upload request (header)
      long fileSize = file.length();

      // Create objects for the initial request
      JsonObject fileMetadata = new JsonObject();
      JsonObject fileObj = new JsonObject();
      fileObj.addProperty("display_name", displayName);

      // Set expiration date for the initial request
      fileObj.addProperty("expiration_time", Instant.now().plus(365, ChronoUnit.DAYS).toString());
      fileMetadata.add("file", fileObj);

      // Initial upload request to get upload URL
      RequestBody initialBody = RequestBody.create(
              new Gson().toJson(fileMetadata),
              MediaType.parse("application/json")
      );

      // Create the initial upload URL
      String uploadInitialUrl = pdfUploadUrl + apiKey;

      // Create the initial request with the headers and the body
      Request initialRequest = new Request.Builder()
              .url(uploadInitialUrl)
              .addHeader("X-Goog-Upload-Protocol", "resumable")
              .addHeader("X-Goog-Upload-Command", "start")
              .addHeader("X-Goog-Upload-Header-Content-Length", String.valueOf(fileSize))
              .addHeader("X-Goog-Upload-Header-Content-Type", PDF_MIME_TYPE)
              .post(initialBody)
              .build();

      // Execute the initial request and catch any exceptions
      try (Response initialResponse = client.newCall(initialRequest).execute())
      {
         // Extract upload URL from the response headers
         String uploadUrl = initialResponse.header("X-Goog-Upload-Url");

         // Check if the upload URL is null
         if (uploadUrl == null)
         {
            return null;
         }

         // Prepare file upload
         RequestBody fileBody = RequestBody.create(file, MediaType.parse(PDF_MIME_TYPE));

         // Create the upload request with the url, headers and body
         Request uploadRequest = new Request.Builder()
                 .url(uploadUrl)
                 .addHeader("Content-Length", String.valueOf(fileSize))
                 .addHeader("X-Goog-Upload-Offset", "0")
                 .addHeader("X-Goog-Upload-Command", "upload, finalize")
                 .post(fileBody)
                 .build();

         // Execute the upload request and catch any exceptions
         try (Response uploadResponse = client.newCall(uploadRequest).execute())
         {
            // Check if the response is successful
            if (!uploadResponse.isSuccessful())
            {
               // Display a message indicating the error uploading the file
               Prompt.showApplicationMessage("Error uploading file");

               // If the response is not successful, return null
               return null;
            }//if

            // Check if the response body is null
            if (uploadResponse.body() == null)
            {
               // Display a message indicating the error uploading the file
               Prompt.showApplicationMessage("Error uploading file");

               // If the response body is null, return null
               return null;
            }

            // Return the response body as a string
            return uploadResponse.body().string();
         }
      }
      // Catch any exceptions and display an error message
      catch (Exception e)
      {
         // Display a message indicating the error uploading the file
         Prompt.showApplicationMessage("Exception uploading file");

         // Return null
         return null;
      }
   }//uploadFile

   /*
    * Method to create the prompt part for the request body
    * @return - the prompt part (text prompt for the AI)
    */
   private Map<String, Object> getPromptPart()
   {
      // Create a map for the prompt part (text prompt for the AI)
      Map<String, Object> promptPart = new HashMap<>();

      // Parameters for the AI request indicating the prompt to use for the response
      promptPart.put("text", prompt);

      // Return the created prompt part
      return promptPart;
   }//getPromptPart

   /*
    * Method to create the file data part for the request body
    * @return - the file data part (data about the PDF file)
    */
   private Map<String, Object> getDataPart()
   {
      // Create a map for the file part (data about the PDF file)
      Map<String, Object> filePart = new HashMap<>();

      // Parameters for the AI request indicating the type of content to use for the response
      // In this case a PDF file about Diabetes
      filePart.put("mime_type", "application/pdf"); // Set the MIME type to PDF
      filePart.put("file_uri", pdfUri); // Set the URI of the PDF file

      // Add the created file data part to the parameter (file_data parameter)
      Map<String, Object> fileDataPart = new HashMap<>();
      fileDataPart.put("file_data", filePart);

      // Return the created file data part
      return fileDataPart;
   }//getDataPart

   /**
    * Method to execute the request to the AI and get the response
    *
    * @param request - the request to execute
    * @return - the response from the API (the bot response)
    */
   private String executeRequest(Request request)
   {
      // Attempt to execute the request and get the response
      try (Response response = client.newCall(request).execute())
      {
         // Check if the response is successful
         if (response.isSuccessful())
         {
            // Declare a Gson object to parse the response JSON
            Gson gson = new Gson();

            // Check if the response body is null or empty
            if (response.body() == null)
            {
               return "Sorry, I am unable to process your request at this time.";
            }//if

            // Parse the response JSON into a GeminiResponse object
            GeminiResponse geminiResponse = gson.fromJson(response.body().string(), GeminiResponse.class);

            // Get the text parts from the response and concatenate them into the bot response
            // In this response, the text parts are the candidates' content
            // This line takes the first candidate and gets the content parts
            List<String> textParts = geminiResponse.getCandidates().getFirst()
                    .getContent().getParts().stream().map(Part::getText).toList();

            // Create a StringBuilder to concatenate the text parts into a single bot response
            // Using a StringBuilder here due to the IDE warning about using the '+' operator to concatenate strings
            StringBuilder botResponse = new StringBuilder("\n\n**********************************\n");
            for (String textPart : textParts)
            {
               botResponse.append(textPart);
            }

            // Return the bot response as a string
            return botResponse.toString();
         } else
         {
            // If the response is not successful, show an error message with the response code
            Prompt.showApplicationMessage("Request failed with code: " + response.code() + "\n");
            return "Request failed";
         }
      }
      // Catch any exceptions and display an error message
      catch (Exception e)
      {
         Prompt.showApplicationMessage("Exception sending request: " + e.getMessage());
         return "Sorry, Unable to process the AI response at this time. Please try again later.";
      }
   }//executeRequest
}//class
