import java.util.HashSet;
import java.util.Objects;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
    	
    	HashSet<Employee> hs= new HashSet<Employee>();
    	
    	int num=Integer.parseInt(IO.readln());
    	
    	for(int i=0;i<num;i++)
    	{
    		int employeeid=Integer.parseInt(IO.readln());
    		String name=IO.readln();
    		Employee e=new Employee(employeeid, name);
    		hs.add(e);
    		IO.println("Hash Code: "+e.hashCode());
    	}
    	IO.println(hs.size());
    }
}

class Employee
{
	private int employeeid;
	private String name;
	public Employee(int employeeid, String name) {
		super();
		this.employeeid = employeeid;
		this.name = name;
	}
	@Override
	public int hashCode() {
		return 1;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return employeeid == other.employeeid;
	}
	
	
}
