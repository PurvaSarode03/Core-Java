package finalKeyword;

final class Emp{  //(we can't extend final class)
	final String name="purva";
	
	
	final public void displayInfo(){  //(we can't  override final method)
//		name="sharma";   (this line gives error bcoz we can't change the  value of final variable )
		System.out.println(name);
		}
}
public class Main {
	public static void main(String[] args) {
		Emp emp= new Emp();
		emp.displayInfo();
				}
}
