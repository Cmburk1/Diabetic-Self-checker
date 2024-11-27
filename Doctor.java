package user;

import java.util.Scanner;

/****
 ***** Created by pcurr on 15/11/2024
 ***** UPDATE PROGRAM DESCRIPTION
 *****/

public class Doctor extends User{
    String practice;

    Scanner keyboard = new Scanner(System.in);


    public Doctor (String name, String id, String practice) {
        super(name, id);
        this.practice = practice;
    }

    protected long getId(){
        return id;
    }

    protected String [][] inputArrayOfPatients(int numberOfPatients){

        int SIZE = numberOfPatients, index;
        String[][] patientsData= new String[2][SIZE];

        for(index=0; index<=SIZE; index++){
            System.out.println("Please enter the name of the patient number " + (index+1) + " to be evaluated:");
            patientsData[0][index] = keyboard.nextLine();
            System.out.println("Please enter the Date of Birth (dd/MM/yyyy) of the patient number " + (index+1) + " to be evaluated:");
            patientsData[1][index] = keyboard.next();

        }
        return patientsData;
    }
}//class
