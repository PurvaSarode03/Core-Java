package q5_comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;


//Comparator is an interface in Java used to define custom sorting orders for objects. It uses the compare() method.

public class Emp2  implements Comparator<Emp2>{
	
	String name;
	int id;
	

	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}

	

	@Override
	public String toString() {
		return "Emp2 [name=" + name + ", id=" + id + "]";
	}

@Override
public int compare(Emp2 o1, Emp2 o2) {
	// TODO Auto-generated method stub
	return o1.name.compareTo(o2.name);
}

	
public static void main(String[] args) {
	
	Emp2 emp2 = new Emp2();
	emp2.setName("xyz");
	emp2.setId(1);
	
	Emp2 emp3 = new Emp2();
	emp3.setName("abc");
	emp3.setId(2);
	
	Emp2 emp4 = new Emp2();
	emp4.setName("trushna");
	emp4.setId(3);
	
	List<Emp2> db = new ArrayList<Emp2>();
	db.add(emp2);
	db.add(emp3);
	db.add(emp4);
	
	System.out.println("before sorting");
	Iterator<Emp2> iterator=db.iterator();
	while (iterator.hasNext()) {
		Emp2 emp22 = (Emp2) iterator.next();
		System.out.println(emp22);
		
	}
	
	System.out.println("after sorting");
    Collections.sort(db,new Emp2());          
    Iterator<Emp2> iterator2= db.iterator();
    while (iterator2.hasNext()) {
		Emp2 emp22 = (Emp2) iterator2.next();
		System.out.println(emp22);
		
	}
    }
}
