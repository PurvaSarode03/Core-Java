package inheritance;
 
class Ceo{
	public void displnfo() {
		System.out.println("rules...");
	}
}

class Manager extends Ceo{
	@Override
	public void displnfo() {
		System.out.println("Manager rules");
	}
	
}

class Emp extends Manager{
	@Override
	public void displnfo() {
		System.out.println("Emp rules");
	}
}

class Accountant extends Manager{
	@Override
	public void displnfo() {
		System.out.println("Accountant rules..");
	}
}


public class Main {
public static void main(String[] args) {
	Ceo ceo= new Ceo();
	Manager manager= new Manager();
	Emp emp= new Emp();
	Accountant accountant= new Accountant();
	
	ceo.displnfo();
	manager.displnfo();
	emp.displnfo();
	accountant.displnfo();
}
}
