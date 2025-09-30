package practice;

public class OopsEncapsulation {

	public static void main(String[] args) {
	//to keep employee details safe and allow controlled access/modification using encapsulation.
     Employee emp = new Employee();
     
     emp.setName("Charu");
     emp.setAge(26);
     emp.setSalary(30000);    
     
     System.out.println("Employee Name:"+emp.getName());
     System.out.println("Employee Age:"+emp.getAge());
     System.out.println("Employee Salary:"+emp.getSalary());
	}
}
//public static  - should be defined in other class
 class Employee{
	//private variables - can not accessed directly from outside the class - encapsulation
	private String name;
	private int age;
	private double salary;
	//public getter & setter methods to access private data
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	public double getSalary() {
		return salary;
	}
	public void setName(String name) {
		//we can also add validation here
		this.name = name;
	}
	public void setAge(int age) {
		if(age>18) {
		this.age = age;
		}
		else {
			System.out.println("Age must be above 18");
		}
	}	
	public void setSalary(double salary) {
		if(salary>=0) {
			this.salary=salary;
		}
		else {
			System.out.println("Salary must be non-negative");
		}
	}
}