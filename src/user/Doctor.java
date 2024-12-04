package user;
/****
 ***** Created by pcurr on 15/11/2024
 ***** UPDATE PROGRAM DESCRIPTION
 *****/

public class Doctor extends User{
    String practice;

    public Doctor (String name, String id, String practice) {
        super(name, id);
        this.practice = practice;
    }//constructor

    public long getId(){
        return id;
    }//getID
}//class
