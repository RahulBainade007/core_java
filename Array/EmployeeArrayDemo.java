package Array;

public class EmployeeArrayDemo {

	public static void main(String[] args) {
		
		int size=Integer.parseInt(IO.readln("Enter Array size :- "));
		Employee employee[]= new Employee[size];
		
		
		for(int i=0;i<size;i++)
		{
			int id=Integer.parseInt(IO.readln("Employee ID :- "));
			String name=IO.readln("Enter Employee name:- ");
			double salary=Double.parseDouble(IO.readln("Enter Employee salary:- "));
			
			employee[i]=new Employee(id, name, salary);
		}
	
		IO.println("===== Employee Details =====");
		for(Employee e: employee)
		{
			IO.print(e);
			IO.println();
		}
	}

}
class Employee
{
	private int id;
	private String name;
	private double salary;
	
	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	
	
	
}