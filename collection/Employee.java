package collection;

public class Employee implements Comparable<Employee>{

	private int employeeid;
	private String name;
	
	
	public Employee(int employeeid, String name) {
		super();
		this.employeeid = employeeid;
		this.name = name;
	}


	@Override
	public int compareTo(Employee o) {
		// TODO Auto-generated method stub
		return Integer.compare(this.employeeid,o.employeeid);
	}
	public void display()
	{
		IO.println("Employee ID: "+employeeid+", Employee Name: "+name);
	}

	
}
