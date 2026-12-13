//include all siz important methods of the Object class
// 1. clone()
// 2. equals()
// 3. hashCode()
// 4. toString()
// 5. getClass()
// 6.finalize()

public class Clone implements Cloneable {
	String name;;
	int id;
	
	public Clone(String name, int id) {
		super();
		this.name = name;
		this.id = id;
	}
	

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}
	
	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		return super.equals(obj);
	}
	
@Override
public int hashCode() {
	// TODO Auto-generated method stub
	return super.hashCode();
}
		@Override
	public String toString() {
		return "Clone [name=" + name + ", id=" + id + "]";
	}
 @Override
	protected void finalize() throws Throwable {
		// TODO Auto-generated method stub
		super.finalize();
	}

	public static void main(String[] args) throws CloneNotSupportedException {
		Clone obj= new Clone("purva",1);
		Clone obj2= (Clone) obj.clone();
		System.out.println(obj2);
		System.out.println(obj.equals(obj2));
		System.out.println(obj.hashCode());
		System.out.println(obj.getClass().getName());
    Clone obj3= new Clone("pqr", 3);
		obj3=null;
		System.gc();
		System.out.println(obj3);
		
	}

}
