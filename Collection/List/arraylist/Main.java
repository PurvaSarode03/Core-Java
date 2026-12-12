package q1_ArrayList;

import java.util.ArrayList;
import java.util.List;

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
        
        
        List<Emp> list= new ArrayList<Emp>();
        list.add(emp);
        list.add(emp2);
        list.add(emp3);
        list.add(emp4);
        
        
        OperationImplementation  implementation=new OperationImplementation();
        implementation.add(list);

        implementation.show();
        implementation.update("abc", 1, 7678);
        implementation.show();
        implementation.delete(2);
        implementation.show();
        implementation.search(3);
      
        
        
        
		
	}

}
