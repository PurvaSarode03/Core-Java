package innerclass;

public class Outer {
	private int id=2;
	String name="purva";
	
	class Inner{
		void innerMeth() {
			System.out.println(id); //acces private variable
		}
	}
	
	public static void main(String[] args) {
		Outer outer= new Outer();
		Outer.Inner inner =outer.new Inner();
		inner.innerMeth();
	}

}
