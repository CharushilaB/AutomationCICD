package practice;

public class OopsAbstractionAndInterface {

	public static void main(String[] args) {
	Payment p1 = new CreditCardPayment();
	p1.makePayment(1500);
	p1.generateReceipt();
	
	Payment p2 = new UpiPayment();
	p2.makePayment(5000);
	p2.generateReceipt();
		}
	}
	//Interface (Contract for all Payment Methods)
	interface Payment{
		void makePayment(double amount);
		void generateReceipt();
	}	
	//Abstract Class (Partial implementation + common behavior)
	abstract class OnlinePayment implements Payment{
		@Override
		public void generateReceipt() {
			System.out.println("Receipt generated successfully");
		}
		//Abstract method - forces child classes to provide implementation
		public abstract void makePayment(double amount);
	}
	//Concrete Class 1: Credit Card Payment
	class CreditCardPayment extends OnlinePayment{
		@Override
		public void makePayment(double amount) {
			System.out.println("Paid Rs. "+ amount + " using Credit Card");
		}
	}
	//Concrete Class 2: UPI Payment
	class UpiPayment extends OnlinePayment{
		@Override
		public void makePayment(double amount) {
			System.out.println("Paid Rs. "+ amount + " using UPI");
		}
	}
	
/*This defines a contract that says: "Any class that wants to be a payment 
 method must provide implementation for makePayment() and generateReceipt()."
It contains only method declarations, no method body.
Interfaces are 100% abstract 
Used To enforce that all types of payments follow a common behavior, without saying how it should be done.*/
