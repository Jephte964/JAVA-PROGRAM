import java.util.Scanner;

public class StudentGradeChecker {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter student marks: ");
        int marks = input.nextInt();

        if (marks >= 90 && marks <= 100) {
            System.out.println("Your marks are outstanding, your grade is an A");
        }
        else if (marks >= 75 && marks <= 89) {
            System.out.println("Your marks are great, your grade is a B");
        }
        else if (marks >= 50 && marks <= 74) {
            System.out.println("You got an average grade, C");
        }
        else if (marks >= 0 && marks < 50) {
            System.out.println("You need to pull up your socks, you got an F");
        }
        else {
            System.out.println("Invalid marks entered. Please enter a value between 0 and 100.");
        }

        input.close();
    }
}