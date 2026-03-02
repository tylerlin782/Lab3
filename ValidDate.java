//import Scanner
import java.util.Scanner;
/**
* Program Description
* 1) Sees if the date is valid or not
*
* @author Tyler Lin
* @version v1.0
* @since 3/1/2026
*/
public class ValidDate { //Remove _Starter.
    public static void main (String[] args){
    //int vars for month, day, year
    int month, day, year;

    //String vars for temp, output
    String temp, output;
    
    //Create a Scanner object
    Scanner keyboard = new Scanner(System.in);
    
    //Update delimiter to "/"
    keyboard.useDelimiter("/");
    
    //create a blank output, output = "";
    output = "";
    
    //Message to have users enter date in mm/dd/yyyy format
    System.out.print("Enter date (mm/dd/yyyy): ");
    
    //use Scanner object to assign month
    month = keyboard.nextInt();
    
    //use Scanner object to assign day
    day = keyboard.nextInt();
    
    temp = keyboard.nextLine().substring(1); //ie, assigns "2022" to temp, if /2022 is in the buffer!
    year = Integer.parseInt(temp); //use Integer wrapper class to convert temp to int, year = Integer.parseInt(temp)
    
    
    //create an isValid flag set to false;
    boolean isValid = false;
    
    ////Create if-else if to look for when:
    ////Section 1, day is less than 1
    if (day < 1)  ////Section 1, day is less than 1
    //Update output to something like - Can never have less than 1 day in a month.
        output = "Cannot have less than 1 day in a month";
    
    else if (day > 31) //Update output to something like - Can never have more than 31 days in a month.
        output = "Cannot have more than 31 days in any month.";
////Section 3, btw 1 and 31 days, can use a switch that evaluates months with intentional bleed through

else{
    switch(month){
    ////Cases for all 31 day months
    case 1: case 3: case 5: case 7: case 8: case 10: case 12: //fill in other cases for months with 31 days
    //update isValid to true
        isValid = true;
        break; //prevent bleed through here with ?
        
    ////Cases for all 30 day months
    case 4: case 6: case 9: case 11: //replace X
    //fill in other cases for 30 day months
    
    if(day <= 30) //replace X
    //update isValid to true
        isValid = true;
    else
    //Update output to something like - Can not have 31 days for this month.
        output = "Cannot have 31 days in this month.";
    //prevent bleed through here with ?
        break;
    ////This is February
    case 2:
    //create isLeapYear flag and set to false
        boolean isLeapYear = false;
        
        if(year % 400 == 0 || (year %4 == 0 &&! (year % 100 == 0)))
    ////Carefully look at || and && combo
    //update isLeapYear flag to true
        isLeapYear = true;
        if (isLeapYear){ ////use isLeapYear flag
            if (day <=29)
                isValid = true;
            else
                output = "Cannot have 30 or more days in a non-leap year.";
            }
    else{ ////non-leap year
        if(day <= 28) //Update X
            isValid = true;
        //Update isValid to true
        else
            output = "Cannot have 29 or more days in a non-leap year.";
        //Update output to something like - Can not have 29 or more days in a non-leap year.
    }
    //prevent bleed through here with ?
    break;
    ////end case 2:
    //Default case if month is not between 1 and 12
    default:
        //Update output to something like - Months must be btw 1 and 12.
        output = "Months must be 1 to 12.";
    }////End of switch
    }////End of else section for multibranch if-else if
    //// Output section using isValid flag
    if (isValid) ////if isValid is true statement below will run
    //Print month/day/year is a valid date.
        System.out.println(month + "/" + day + "/" + year + " is a valid date.");
    else
    //Print month/day/year is not a valid date. + output
        System.out.println(month + "/" + day + "/" + year + "/" + " is not a valid date. " + output);
        
}////end main
}////end class
