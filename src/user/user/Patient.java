package user;

import visit.Evaluate;
import visit.Visit;

import java.util.Date;

/****
 ***** Created by pcurr on 15/11/2024
 ***** Patient Subclass of User Super
 *****/

public class Patient extends User {

    //Instance variable DOB
    private Date birthDate;

    public Patient(String type, String name, Date birthDate) {
        super (type, name);
        this.birthDate = birthDate;
    }//constructor

    protected double calculateAge(){
        //calculate age from birthdate
        long ageInMillis = new Date().getTime() - birthDate.getTime();
        return (double) ageInMillis / (1000L * 60 * 60 * 24 * 365);
    }//calculateAge

    public long getId(){
        return id;
    }//getId

}//class
