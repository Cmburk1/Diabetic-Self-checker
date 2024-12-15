/****
 ***** Created by Eduardo González Jaimes on 18/11/24
 ***** Class that represents the response from the Gemini API, and it contains a list of candidates sent by the API.
 ***** Objects built taken as a reference the API documentation in https://ai.google.dev/api/generate-content
 ****/

package bot;

import java.util.List;

public class GeminiResponse
{
   // Declare variable
   private List<Candidate> candidates;

   /**
    * Method to get the candidates list
    *
    * @return - the candidates list
    */
   public List<Candidate> getCandidates()
   {
      return candidates;
   }//getCandidates
}//class
