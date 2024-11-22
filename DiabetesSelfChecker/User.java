package DiabetesSelfChecker;

import java.util.Scanner;

/****
 ***** Created by pcurr on 15/11/2024
 ***** ABSTRACT SUPERCLASS
 *****/

abstract public class User {

   /*Having user as superclass ensures reusability we can add other user types in future if need be e.g.
   admin, nurse, auditor, carer etc...

   Also allows simple abstract methods to be overridden by details in subclasses with more specific information
    */

   String userType;// i.e. patient, doctor, nurse, carer
   String userName;// either patient or doctor
   String userID; //unique reference we'll generate for patient or expect to be provided for doctor

   //Abstract method that will be overridden by subclass method
  abstract void askMetrics();

  //Abstract method that will be overridden by subclass evaluating collected data
  abstract void evaluateMetrics();

  //Abstract method that will be overridden by subclass method
  abstract void printMetrics();

}//class
