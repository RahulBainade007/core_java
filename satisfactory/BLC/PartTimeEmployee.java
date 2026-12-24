package satisfactory.BLC;

public class PartTimeEmployee implements Employee {

	
	private String EmployeeType;
	
	PartTimeEmployee(String EmployeeType)
	{
		this.EmployeeType=EmployeeType;
	}
	
	@Override
	public void calculateSalary() {
		
		IO.println("Monthly Salary: Rs. 15000");
	}

	@Override
	public void displayRole() {
		IO.println("Creating Part Time Employee...");
        IO.println("Role: Part Time Employee");
	}

}
