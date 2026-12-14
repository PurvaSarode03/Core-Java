package covainatReturnType;
//Covariant return type: In Java, when a child class overrides a parent class method, 
//it can return a more specific (child class) type instead of the parent's return type.

class Animal{
	Animal getAnimal() {   //Animal is a return type of this method
		System.out.println("this is animal");
		return new Animal(); //returns Animal class obj
	}
}

class Dog extends Animal{
	@Override
	Dog getAnimal() {
		System.out.println("This is dog");
		return new Dog();
	}}
public class Main {
public static void main(String[] args) {
	Animal a= new Dog();   //Animal=reference type (parent class) // new Dog() = actual object created (child class).
		a.getAnimal();
		}}
	//Java checks which object's method should execute.
//Since the actual object is Dog, Java calls the overridden method inside the Dog class
