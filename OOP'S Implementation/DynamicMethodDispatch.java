package dynamicMethodDispatch;


class Bank{
	public int getRateOfInterest() {
		return 3;
	}
}
class Axis  extends Bank{
	@Override
	public int getRateOfInterest() {
		return 5;
	}
}
class Sbi extends Bank{
	@Override
	public int getRateOfInterest() {
		return 6;
		}
}

public class Main {
	
	public static void main(String[] args) {
		 Bank bank;
		 bank= new Axis();
         System.out.println(bank.getRateOfInterest());
		 
		 bank=new Sbi();
		 System.out.println(bank.getRateOfInterest());
	}

}
