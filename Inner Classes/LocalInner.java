package innerclass;
//A class defined within a method

public class Outer3 {
	
	void meth() {
		final int data=3;
		
		class Inner{
			
		 void innerMeth() {
			 System.out.println("data is"+data);
		 }
			}
		Inner inner= new Inner();
		 inner.innerMeth();
		}
	public static void main(String[] args) {
		Outer3 outer3= new Outer3();
		outer3.meth();
	}

}
