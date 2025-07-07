package Step1.Lec1;
import java.util.Scanner;
public class basics {
    //1
    public static void printNumber(Scanner sc) {
        int n = sc.nextInt();
        System.out.print(n);
    }
    //3
//    Given marks of a student, print on the screen:
//
//    Grade A if marks >= 90
//    Grade B if marks >= 70
//    Grade C if marks >= 50
//    Grade D if marks >= 35
//    Fail, otherwise
    public static void grade(int marks){
        if ( marks >= 90){
            System.out.println("A");
        }
        else if(marks>=70){
            System.out.println("B");
        } else if (marks>=50) {
            System.out.println("C");
        }
        else if(marks>=35){
            System.out.println("D");
        }
        else {
            System.out.println("F");
        }
    }

    //4
    //Switch Case
    //Given the integer day denoting the day number, print on the screen which day of the week it is.
    // Week starts from Monday and for values greater than 7 or less than 1, print Invalid.
    //Ensure only the 1st letter of the answer is capitalised.
    public static void which_day(int day){
        switch (day){
            case 1 :
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7 :
                System.out.println("Sunday");
                break ;
            default:
                System.out.println("invalid");
        }

    }
    public static void main(String[] args){
        printNumber(new Scanner(System.in));
        grade(54);
        which_day(6);
    }
}
