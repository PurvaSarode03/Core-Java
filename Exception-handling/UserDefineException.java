package q1;

class InvalidInput extends Exception{
	public InvalidInput(String msg){
		super(msg);
	}
}

public class UserDefineException {
	public void calculator(int n1,int n2,String operation) throws InvalidInput{
		if(operation=="+") {
			System.out.println(n1+n2);
			
		}else if(operation=="-") {
			System.out.println(n1-n2);
		}
		else if(operation=="*") {
			System.out.println(n1*n2);
		}
		else if(operation=="/") {
			if(n2==0) {
				throw new InvalidInput("input is invalid");
			}else {
				throw new InvalidInput("invalid operation");
			}
		}
		
	}
	public static void main(String[] args) {
		UserDefineException obj= new UserDefineException();
		try {
			obj.calculator(10, 0, "/");
		} catch (InvalidInput e) {
			System.out.println(e);
		}
	}
	
	

}
