package practice;
//main class to test inheritance
public class OopsInheritenceConcept {
	public static void main(String[] args) {
		Car myCar = new Car(); //create object of Car to access its methods
		myCar.startEngine();
		myCar.playMusic();
		myCar.stopEngine();		
	    }
 }
//below classes must be defined in other files (real example -  page object model-base class)
//parent class
 class Vehicle{
	void startEngine() {
		System.out.println("Engine started");
	}
	 void stopEngine() {
		System.out.println("Engine stopped");
	}
}
//child class
 class Car extends Vehicle{
	public static void playMusic() {
		System.out.println("Music is playing in car");
	}
}

