package visit;

import java.io.IOException;
import java.util.Scanner;

/****
 ***** Created by pcurr on 15/11/2024
 ***** DiabetesHealthCheckerApplication
 *****/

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
