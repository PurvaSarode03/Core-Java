//static import= Static import allows us to access static members (variables and methods) of a class directly without using the class name
import static java.lang.System.*;
import  static java.lang.Math.*;

public class StaticImport {
public static void main(String[] args) {
	
	out.println("hello"); //now no need of system.out.println
	
	System.out.println(Math.sqrt(100)); //without static import
	
	System.out.println(sqrt(25)); //sqrt() and max() are static methods of the Math class.
	
	System.out.println(max(25,10)); //We need to write Math. before calling them.
	
}
	
}
