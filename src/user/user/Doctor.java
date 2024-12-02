package user;

/****
 ***** Created by pcurr on 15/11/2024
 ***** Doctor subclass of User Super
 *****/

public class Doctor extends User{
    //declare instance variable
    String practice;

    public Doctor (String type, String name, String practice) {
        super(type, name);
        this.practice = practice;
    }//constructor

    public long getId(){
        return id;
    }//getId
}//class
