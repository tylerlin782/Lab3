import java.util.Scanner;
//import Scanner
/**
* ProbChall_1 asks...(fill in)
* 1) Convert numbers 1,2,3 to roman numerals
*
* @author Name, optional email
* @version v1.0
* @since date
*/
public class ProbChall_1 { //Remove _Starter.
    public static void main (String[] args){
    //create an int to be used for the switch
    int number;
    
    //Create a Scanner object tied to the keyboard
    Scanner keyboard = new Scanner(System.in);
    
    //Message to the user, what do you want them to enter
    System.out.print("Enter a number 1 and 3: ");
    
    // Get Input
    number = keyboard.nextInt();
    
    //Use Scanner object to assign value to int created above
    switch(number){//Message to user saying # converted to Roman Numeral is ?
        case 1:
            System.out.println("1 Converted to Roman Numeral is I");
            break;
            
        case 2:
            System.out.println("2 Converted to Roman Numeral is II");
            
        case 3:
            System.out.println("3 Converted to Roman Numeral is III");
            break;
    //If you don't have this, you will bleed through to other cases
    ////Repeat for cases 2&3
    ////What can you use as a catch all if the user does not enter a number from 1->3
    //Message to user indicating <input-what was entered> + was not not a valid number, must be btw 1->3
    default:
        System.out.println(number + " was not a valid number. Must be between 1-> 3");
        break;
    //Not that you need this here since you will not be able to bleed thru, but it is considered proper
}
}
}