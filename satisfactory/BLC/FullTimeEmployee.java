package satisfactory.BLC;

public class FullTimeEmployee implements Employee
{
private String EmployeeType;

FullTimeEmployee(String EmployeeType)
{
this.EmployeeType=EmployeeType;
}
	
public void calculateSalary() {
		
		IO.println("Monthly Salary: Rs. 30000");
	}

	@Override
	public void displayRole() {
		IO.println("Creating Full Time Employee...");
        IO.println("Role: Full Time Employee");
	}

}
