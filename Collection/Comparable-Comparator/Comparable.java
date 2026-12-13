package q5_comparable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
////Comparable is an interface in Java used to define the natural/default sorting 
//order of objects. It uses the compareTo() method


public class Emp implements Comparable<Emp> {
	
	String name;
	int id;
	double sal;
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
	public double getSal() {
		return sal;
	}
	public void setSal(double sal) {
		this.sal = sal;
	}
	@Override
	public String toString() {
		return "Emp [name=" + name + ", id=" + id + ", sal=" + sal + "]";
	}
	@Override
	public int compareTo(Emp o) {
		// TODO Auto-generated method stub
		return Integer.compare(this.id, o.id);
	}
	
	public static void main(String[] args) {
		Emp  emp= new Emp();
		emp.setId(2);
		emp.setName("purva");
		emp.setSal(1222);
		
		Emp emp2 = new Emp();
		emp2.setId(1);
		emp2.setName("pooja");
		emp2.setSal(1111);
		
		
		ArrayList<Emp> list= new ArrayList<Emp>();
		list.add(emp);
		list.add(emp2);
		
		
		System.out.println("before sorting");
	Iterator<Emp> iterator= list.iterator();
	while (iterator.hasNext()) {
		Emp emp3 = (Emp) iterator.next();
		System.out.println(emp3);
		
		
		
	}
	
	System.out.println("after sorting");
	Collections.sort(list);
	
	Iterator<Emp> iterator2= list.iterator();
	while (iterator2.hasNext()) {
		Emp emp3 = (Emp) iterator2.next();
		System.out.println(emp3);
		
	}
	}
	

}
