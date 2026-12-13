package innerclass;
//interface class
	interface Animal{
		void sound() ;
	}
	//normal class
	 class vehicle{
		 void start() {
			 System.out.println("vehicle is starting..");
		 }
	 }
	 //abstract class
	 abstract class Shape{
		 abstract void draw();
	 }
	 
	 public class AnonymousInner{
		 public static void main(String[] args) {
			
			 // 1. Anonymous Inner Class using Interface
			 Animal animal= new Animal() {
				
				@Override
				public void sound() {
					System.out.println("dog barks");
					
				}
			};
			animal.sound();
			
			//2.normal inner class
			vehicle vehicle= new vehicle();
			vehicle.start();
			
			Shape  shape= new Shape() {
				
				@Override
				void draw() {
					System.out.println("circle");
					
				}
			};
			shape.draw();
			
		}
		 
	 }
	



