package practice;

public class OopsPolymorphismMethodOverloading {
	public static void main(String[] args) {
		Calculator calc = new Calculator();
		System.out.println("Sum of 2 integers: "+calc.add(10, 20));
		System.out.println("Sum of 3 integers: "+calc.add(30, 40, 10));
		System.out.println("Sum of 2 doubles: "+calc.add(5.2, 2.0));

	}

}//Method overloading (same method name, different parameters within same class) - (real example - reverse string function)
 class Calculator{
	 //Method with 2 int parameters
	int add (int a, int b) {
		return a + b;
	}
	 //Method with 3 int parameters (overloaded method)
	int add (int a, int b, int c) {
		return a + b + c;
	}
	 //Method with 2 double parameters (overloaded method)
	double add (double a, double b) {
		return a + b ;
	}
}
