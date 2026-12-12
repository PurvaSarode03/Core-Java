package q2_map;

import java.util.HashMap;

public class Main {
public static void main(String[] args) {
	
	Emp emp= new Emp();
	emp.setId(1);
	emp.setName("purva");
	emp.setSal(6687687);
	
	
	Emp emp2= new Emp();
	emp2.setId(2);
	emp2.setName("sayali");
    emp2.setSal(876868);
    
    Emp emp3= new Emp();
    emp3.setId(3);
    emp3.setName("bhavesh");
    emp3.setSal(34235);
    
    HashMap<Integer,Emp> map = new HashMap<Integer, Emp>();
    map.put(1, emp);
    map.put(2, emp2);
    map.put(3, emp3);
    
    OperationImplementation implementation = new OperationImplementation();
    implementation.add(map);
    implementation.show();
    implementation.update(1, emp3);
    implementation.show();
    implementation.search(2);
    implementation.delete(3);
    implementation.show();
	
	
}
}
