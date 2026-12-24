package satisfactory.ELC;

import satisfactory.BLC.Employee;
import satisfactory.BLC.EmployeeFactory;

public class EmployeeSalaryDemo {

	public static void main(String[] args) {
		
		EmployeeFactory e=new EmployeeFactory();
		String EmployeeType=IO.readln("Enter Employee Type[Fulltime / PartTime]: ");
	    
		Employee e1=e.getEmployee(EmployeeType);
		
		if(e1!=null)
		{
			e1.displayRole();
			e1.calculateSalary();
		}
		else
		{
			IO.println("Invalid Employee Type !");
		}
	}

}
