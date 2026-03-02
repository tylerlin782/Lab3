//import Scanner
import java.util.Scanner;
/**
* ProbChall_4 asks the user to input...
* 1) List the steps
*
* @author <Name>, <optional email>
* @version v1.0
* @since <date>
*/
public class ProbChall4 //Remove _Starter.
{
public static void main (String[] args){
    //int vars for 3 exams (ie exam1)
    int exam1, exam2, exam3;
    
    //double var for avg
    double avg;
    
    //char var for grade
    char grade;
    
    //get user input for each exam via Scanner.
    Scanner keyboard = new Scanner(System.in);
    
        System.out.print("Enter Exam 1 Score: ");
    exam1 = keyboard.nextInt();
    
    System.out.print("Enter Exam 2 Score: ");
    exam2 = keyboard.nextInt();
    
    System.out.print("Enter Exam 3 Score: ");
    exam3 = keyboard.nextInt();
    
    //figure out average, make sure you generate a double by casting with (double) or using 3.0 in denominator
    avg = (double)(exam1 + exam2 + exam3) / 3;
    
    
    //Create Multibrach if-else if based on scores that sets appropriate letter grade (char) for each branch
    if (avg >= 90)
        grade = 'A';
    else if (avg >= 80)
        grade = 'B';
    else if (avg >= 70)
        grade = 'C';
    else if (avg >= 60)
        grade = 'D';
    else
        grade = 'F';
    
    
    ////console output
    System.out.printf("Average: %.1f\nLetter Grade: %c", avg, grade);
    
    keyboard.close();
    //Use printf along with %c and %.1f placeholders so that average is 1 decimal place and letter grade is on next line
}////end main
}///