package user;

import visit.Evaluate;
import visit.Visit;

import java.util.Date;

/****
 ***** Created by pcurr on 15/11/2024
 ***** Patient Subclass of User Super
 *****/

public class Patient extends User {

    //create metrics Object
    private Date birthDate;

    public Patient(String type, String name, Date birthDate) {
        super (type, name);
        this.birthDate = birthDate;
    }

    protected double calculateAge(){
        //calculate age from birthdate
        long ageInMillis = new Date().getTime() - birthDate.getTime();
        return (double) ageInMillis / (1000L * 60 * 60 * 24 * 365);
    }

    public long getId(){
        return id;
    }

}//class
