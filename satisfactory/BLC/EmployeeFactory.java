package satisfactory.BLC;

public class EmployeeFactory {
	
	public Employee getEmployee(String EmployeeType)
	{
		switch(EmployeeType.toLowerCase()) 
		{
		case "fulltime": return new FullTimeEmployee(EmployeeType);
		case "parttime": return new PartTimeEmployee(EmployeeType);
		default:return null;
		}
		
	}

}
