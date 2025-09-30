package practice;

import java.util.Scanner;
public class PrimeNumber {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a Number: ");
		int number = scan.nextInt();

		if (isPrime(number)) {
			System.out.println("The given number " + number + " is a prime number");
		} else {
			System.out.println("The given number " + number + " is not a prime number");
		}
	}

	private static boolean isPrime(int n) {
		if (n <= 1) {
			return false;
		}
		for (int i = 2; i <=Math.sqrt(n); i++)
			if (n % i == 0) {
				return false;
			}

		return true;
	}
}
/*
 class Main {
    public static void main(String[] args) {
        System.out.println("Prime numbers from 1 to 100 are:");
        for(int i=1; i<=100; i++){
        if(isPrime(i)){
            System.out.print(i + " ");
        }
    }
}
    public static boolean isPrime(int num){
        if(num <= 1){
            return false;
        }
        else{
            for(int i=2; i<=Math.sqrt(num); i++){
                if(num % i == 0){
                    return false;
                }
            }
        }
        return true;
    }
*/
 
//prime number is a number divisible by itself and 1.(should have factors more than 1)
/*Initialization (int i = 2): The loop starts with i set to 2, which is the smallest prime number.
 * Why Math.sqrt(n)?--> If n has a factor greater than its square root, it must
 * also have a corresponding factor smaller than its square root. Therefore,
 * checking up to the square root is sufficient.
 */