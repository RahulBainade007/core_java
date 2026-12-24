package BLC;

public class Employee {

	protected int employeeId;
	protected String employeeName;
	protected double basicSalary;
	protected double HRAPer;
	protected double DAPer;
	
	
	public Employee(int employeeId, String employeeName, double basicSalary, double HRAPer, double DAPer) {
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.basicSalary = basicSalary;
		this.HRAPer = HRAPer;
		this.DAPer = DAPer;
	}

	public void displayinfo() {
		
		IO.println("employeeId:- "+employeeId);
		IO.println("employeeName:- "+employeeName);
		IO.println("basicSalary:- "+basicSalary);
		IO.println("HRAPer:- "+HRAPer);
		IO.println("DAPer:- "+DAPer);
		double total=basicSalary+HRAPer+DAPer;
		IO.println("Gross salary is:- "+total);
	}
	public double calculateGrossSalary() 
	{
		double grossSalary=basicSalary +HRAPer +DAPer;
		return grossSalary;
	}

	


}
