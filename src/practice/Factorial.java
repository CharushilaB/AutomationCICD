package practice;
import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        
        if (number < 0) {
            System.out.println("Number must be non-negative.");
        } else {
            long factorial = 1;
            for (int i = 1; i <= number; i++) {
                factorial *= i;   
                }
            System.out.println("Factorial of " + number + " is: " + factorial);
        }
    }
}
/*
The factorial of 5, denoted as 5!, 
5!=5×4×3×2×1=120 */
/*  factorial *= i;  */