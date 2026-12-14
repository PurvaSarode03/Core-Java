package chapter6;

abstract class Manager{
	public abstract void calSalary();
	public void caltax() {
		System.out.println("tax is 2%");
	}
	
	
}
 class HR extends Manager  {

	@Override
	public void calSalary() {
		System.out.println("salary is 100000");
	}
}
 
 public class Abstract{
	 public static void main(String[] args) {
		HR hr= new HR();
		hr.calSalary();
	}
 }
