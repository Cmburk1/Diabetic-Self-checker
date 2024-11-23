package bot;

import java.util.List;

/****
 ***** Created by Eduardo González Jaimes on 11/18/24
 ***** UPDATE PROGRAM DESCRIPTION HERE
 ****/

public class GeminiResponse
{
   private List<Candidate> candidates;

   public List<Candidate> getCandidates()
   {
      return candidates;
   }

   public void setCandidates(List<Candidate> candidates)
   {
      this.candidates = candidates;
   }
}//class
