package DiabetesSelfChecker;

import java.util.Scanner;

/****
 ***** Created by pcurr on 11/11/2024
 ***** Prompts to capture values with validation
 *****/
public class Prompt{

    static Scanner keyboard = new Scanner(System.in);

    public static String getText(String message){
        System.out.print(message);
        String input = keyboard.nextLine();
        while (input.trim().isEmpty()){
            System.out.println("Empty input, please try again.");
            System.out.print(message);
            input = keyboard.nextLine();
        }
        return input;
    }//getText

    public static int getInt(String message){
        System.out.print(message);
        while(!keyboard.hasNextInt()){
            System.out.println("Invalid input. Please input an integer value.");
            keyboard.next();
            System.out.print(message);
        }
        int result = keyboard.nextInt();
        keyboard.nextLine();
        return result;
    }//getText

    public static double getDouble(String message){
        System.out.print(message);
        while (!keyboard.hasNextDouble()) {
            System.out.println("Invalid input. Please enter a valid number.");
            keyboard.next();
            System.out.print(message);
        }
        double result = keyboard.nextDouble();
        keyboard.nextLine();
        return result;
    }


    public static char getChar(String message){
        char userType;
        while (true) {
            System.out.print(message);
            String input = keyboard.nextLine();
            if (input.length() == 1 && !Character.isDigit(input.charAt(0))) {
                userType = input.charAt(0);
                break;
            } else {
                System.out.println("Invalid input. Please input a single character.");
            }
        }
        return userType;
    }//getChar

    public static void setText(String message, String patientUniqueNumber){
        System.out.println(message + patientUniqueNumber);
    }

}//class
