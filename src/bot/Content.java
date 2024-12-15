/****
 ***** Created by Eduardo González Jaimes on 18/11/24
 ***** Class that represents the content of a response from the Gemini API.
 ***** It contains a list of parts.
 ****/

package bot;

import java.util.List;

public class Content
{
   // Declare variable
   private List<Part> parts;

   /**
    * Method to get the parts list
    *
    * @return - the parts list
    */
   public List<Part> getParts()
   {
      return parts;
   }//getParts
}//class
