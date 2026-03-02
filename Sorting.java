//import Scanner
import java.util.Scanner;
/**
* Program Description
* 1) Reads three non negative numbers and displays them in order
*
* @author Tyler Lin, optional email
* @version v1.0
* @since 1/3/2026
*/
public class Sorting {//Remove _Starter.
public static void main (String[] args){
    //int vars for each number (ie n1) and ints for low, med, high
    int n1, n2, n3;
    int low, med, high;
    
    //Create a Scanner object
    Scanner keyboard = new Scanner(System.in);
    
    //create an input message and use Scanner object collect 3 numbers to be sorted
    System.out.print("Enter three non=negative intergers: ");
    n1 = keyboard.nextInt();
    n2 = keyboard.nextInt();
    n3 = keyboard.nextInt();
    
    ////Look for when n1 is smallest section
    if ((n1<=n2) && (n1<=n3)) {
    //set n1 to low
    low = n1;
    
    //figure out if n2 is smaller or equal to n3,
    if (n2 <= n3) { //if true n2 is ?, n3 is ?
        med = n2;
        high = n3;
    }   else { //else n2 is ?, n3 is ?
        med = n3;
        high = n2;
    }
}
////Above n1 is smallest, now we need to figure out when n2 is smallest section
else if (n2 <= n1 && n2 <= n3) { //n2 is smallest
        low = n2; //set n2 to low
        if (n1 <= n3) { //figure out if n1 is smaller or equal to n3,
            med = n1; //if true n1 is ?, n3 is ?
            high = n3;
        }   else { //else n1 is ?, n3 is ?
            med = n3;
            high = n1;
        }
    }
////Above are n1 and n2 smallest sections. Therefore, by default (else)
else { //set n3 to low
        low = n3;
        //figure out if n1 is smaller or equal to n2,
        if (n1 <= n2) { //if true n1 is ?, n2 is ?
            med =n1;
            high = n2;
        }   else { //else n1 is ?, n2 is ?
            med = n2;
            high = n1;
        }
}
//Message that says - The inputs sorted smallest to largest are: <low> <med> <high>////end main///
System.out.println ("The inputs sorted smallest to largest are: " + low + " " + med + " " + high);
}
}

