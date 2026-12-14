package superKeyword;

//the super keyword is used to refer to the immediate parent class object.
//here are 3 main uses of super:
//1.To access the parent class variable
//2. To call the parent class method
//3. To call the parent class constructor
class ProjectManager2{
	String task1="read";
	String task2="write";
	
	public ProjectManager2(){
		System.out.println("construtor called..");
		
	}
	
	public void gettask() {
		System.out.println("task status");
	}
			
}

class Emp2 extends ProjectManager2{
	String name;
	int id;
	
	@Override
	public void gettask() {
		System.out.println("task 1 is"+super.task1);  // access the parent class variable
		System.out.println("task 2 is "+super.task2);
		super.gettask();
	}
}

public class Main2 {
public static void main(String[] args) {
	Emp2  emp= new Emp2();
	emp.gettask();
}
}
