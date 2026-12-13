package innerclass;
public class Outer2 {
	static String name="purva";
	int id=2;
	
	static class Inner{
		void innermeth() {
			System.out.println("name is "+name);
			
			//System.out.println(id);  (static inner class can't access non static members of outer class)
			
		}
	}
	public static void main(String[] args) {
	Outer2.Inner inner= new Outer2.Inner();
	inner.innermeth();
	
		
	}

}
