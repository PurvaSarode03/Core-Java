package chapter6;
//same ex for programming by contract
interface RDMS{

	void insertdata();
	void updatedata();
	void deletedata();
	void showdata();
}
class Implementor implements RDMS{

	@Override
	public void insertdata() {
		System.out.println("insert the data");
		
	}

	@Override
	public void updatedata() {
		System.out.println("update the data");
		
	}

	@Override
	public void deletedata() {
		System.out.println("delete data");	
	}

	@Override
	public void showdata() {
		System.out.println("show data");
		
	} 
	
}

class Developer1 extends Implementor{
	@Override
	public void insertdata() {
		// TODO Auto-generated method stub
		super.insertdata();
	}
	
	@Override
	public void updatedata() {
		// TODO Auto-generated method stub
		super.updatedata();
	}
}

class Developer2 extends Implementor{
	@Override
	public void deletedata() {
		// TODO Auto-generated method stub
		super.deletedata();
	}
	
	@Override
	public void showdata() {
		// TODO Auto-generated method stub
		super.showdata();
	}
}
public class Interface {
public static void main(String[] args) {
	Developer2 developer2=  new Developer2();
	developer2.deletedata();
	developer2.showdata();
	Developer1 developer1= new Developer1();
	developer1.insertdata();
	developer1.showdata();
}

}
