package q4_objectiteration;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;

//NOTES:-
//An Iterator is an interface in Java used to access elements of a collection one by one in the forward direction.

//  It provides three main methods:
//- hasNext() – Checks whether the next element exists.
//- next() – Returns the next element.
//- remove() – Removes the current element.

//2. Enumeration
//An Enumeration is a legacy interface in Java used to access elements one by one in the forward direction.
//
//It provides two main methods:
//- hasMoreElements() – Checks whether more elements are available.
//- nextElement() – Returns the next element.

//3. ListIterator
//ListIterator is an interface used to iterate through List elements in both forward and backward directions.
//- Forward: hasNext() and next().
//- Backward: hasPrevious() and previous().
//- Can also add, remove and update elements.


public class Main {
	public static void main(String[] args) {
		


	Emp emp= new Emp();
	emp.setName("purva");
	emp.setId(1);
	emp.setSal(1111);
	
	Emp emp2= new Emp();
	emp2.setName("priyanshu");
    emp2.setId(2);	
    emp2.setSal(111000);
    
    Emp emp3 = new Emp();
    emp3.setName("shrushti");
    emp3.setId(3);
    emp3.setSal(289887);

    
    Emp  emp4= new Emp();
    emp4.setName("grishma");
    emp4.setId(4);
    emp4.setSal(3333322);
    
    
    ArrayList<Emp> arrayList= new ArrayList<Emp>();
    arrayList.add(emp);
    arrayList.add(emp2);
    arrayList.add(emp3);
    arrayList.add(emp4);
    
    // imp:ListIterator supports both forward and backward traversal, whereas Iterator supports forward traversal only.
    
    System.out.println("iterator");
	Iterator< Emp> iterator=arrayList.iterator(); //creates an iterator
	while (iterator.hasNext()) {                  //checks whether next element exists
		Emp emp5= (Emp) iterator.next();            // returns the next obj
		System.out.println(emp5);
	}
    
	
	System.out.println("List iterator");
	ListIterator<Emp> iterator2=arrayList.listIterator();
	while (iterator2.hasNext()) {
		Emp emp6 = (Emp) iterator2.next();
		System.out.println(emp6);
	}
    
	
	System.out.println("reverse using list iterator");
	ListIterator<Emp> iterator3=arrayList.listIterator(arrayList.size());
	while (iterator3.hasPrevious()) {
		Emp emp8= (Emp) iterator3.previous();
		System.out.println(emp8);
		

	}
	
	System.out.println("using enumaration");
	Enumeration<Emp> enumeration=Collections.enumeration(arrayList);
	while(enumeration.hasMoreElements()) {
		Emp emp9 = (Emp) enumeration.nextElement();
		System.out.println(emp9);
	}
	
	
	
}
	

}
