package practice;
public class FibbinacciSeries {
	public static void main(String[] args) {

		int n = 10; // Number of terms in the Fibbinacci series
		int firstTerm = 0;
		int secondTerm = 1;
		System.out.println("Fibonacci Series till " + n + " terms:");
		
		for (int i=1; i<=n; ++i) {
			System.out.print(firstTerm + " ");
			int nextTerm = firstTerm + secondTerm;// Compute the next term
			firstTerm = secondTerm;
			secondTerm = nextTerm;// Fibonacci Series till 10 terms: 0 1 1 2 3 5 8 13 21 34
		
		}

	}
}
/*
 * How It Works: Initially, firstTerm is 0 and secondTerm is 1. In the first
 * iteration, the program prints 0, then calculates the next term as 0 + 1 = 1.
 * firstTerm is updated to 1, and secondTerm is updated to 1. In the second
 * iteration, the program prints 1, then calculates the next term as 1 + 1 = 2.
 * firstTerm is updated to 1, and secondTerm is updated to 2. This process
 * continues until the loop has printed n terms of the Fibonacci series.
 */
/*	for (int i = 1; i <= n; ++i) */