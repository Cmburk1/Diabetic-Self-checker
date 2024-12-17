/****
 ***** Created by A Kane on 07/12/2024
 ***** Test class for the Visit class
 *****/

package visit;

import java.io.IOException;

public class VisitTest
{
   public static void main(String[] args) throws IOException
   {
      // Test values assuming already logged in at this point (doctor and patient)
      long testPatientId = 31276372;
      long testDoctorId = 972381727;

      // Create a new Visit object
      Visit testVisit = new Visit(testPatientId, testDoctorId);

      // Register the metrics for the visit
      testVisit.registerMetrics();

      // Read the metrics for the visit
      testVisit.readMetrics(testPatientId);

   }//main
}//class
