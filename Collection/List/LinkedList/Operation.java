package q2_linkedlist;

import java.util.List;

public interface Operation {
	void add(List<Emp> emps);
	
	void update(String name,int id, double sal);
	
	void delete(int id);
	
	void show();
	
	void search(int id);
	
	

}
