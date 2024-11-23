package bot;

import com.google.gson.Gson;
import okhttp3.*;
import data.Data;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/****
 ***** Created by Eduardo González Jaimes on 11/11/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class Chat
{
   final String PATH = "./data/data.txt";

   OkHttpClient client = new OkHttpClient();
   String botUrl = Data.getData(PATH, "url");
   String pdfUrl = Data.getData(PATH, "pdfUrl");
   String apiKey = Data.getData(PATH, "apiKey");
   String prompt, pdfUri;

   private String botResponse;

   public Chat() throws IOException
   {
   }

   public Chat(String pdfIdentifier, String prompt) throws IOException
   {
      this.pdfUri = pdfUrl + pdfIdentifier;
      this.prompt = prompt;
   }

   public String getResponse()
   {
      MediaType mediaType = MediaType.parse("application/json");

      Map<String, Object> filePart = new HashMap<>();
      filePart.put("mime_type", "application/pdf");
      filePart.put("file_uri", pdfUri);

      Map<String, Object> fileDataPart = new HashMap<>();
      fileDataPart.put("file_data", filePart);

      Map<String, Object> promptPart = new HashMap<>();
      promptPart.put("text", prompt);

      Map<String, Object> content = new HashMap<>();
      content.put("parts", new Object[]{
              promptPart,
              fileDataPart
      });

      Map<String, Object> requestBodyMap = new HashMap<>();
      requestBodyMap.put("contents", new Object[]{content});

      String json = new Gson().toJson(requestBodyMap);

      RequestBody body = RequestBody.create(mediaType, json);

      Request request = new Request.Builder().url(botUrl + apiKey)
              .post(body)
              .addHeader("Content-Type", "application/json")
              .build();

      try (Response response = client.newCall(request).execute())
      {
         if (response.isSuccessful())
         {

            Gson gson = new Gson();
            GeminiResponse geminiResponse = gson.fromJson(response.body().string(), GeminiResponse.class);

            List<String> textParts =
                    geminiResponse.getCandidates().getFirst().getContent().getParts().stream().map(Part::getText).toList();

            botResponse = "\n\n**********************************\n";

            for (String textPart : textParts)
            {
               botResponse += textPart;
               System.out.println(textPart);
            }

         } else
         {
            System.err.println("Request failed: " + response.toString());
         }
      } catch (IOException e)
      {
         e.printStackTrace();
         botResponse = "Sorry, I am unable to process your request at this time.";
      }

      return botResponse;
   }

}//class
