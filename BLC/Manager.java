package BLC;

public class Manager {
	
	private int managerId;
	private String managerName;
	private double basicSalary;
	private double HRAPer;
	private double DAPer;
	private double projectAllowance;
	
	
	public Manager(int managerId, String managerName, double basicSalary, double hRAPer, double dAPer,
			double projectAllowance) 
	{
		super();
		this.managerId = managerId;
		this.managerName = managerName;
		this.basicSalary = basicSalary;
		this.HRAPer = HRAPer;
		this.DAPer = dAPer;
		this.projectAllowance = projectAllowance;
	}
	
public void displayinfo() {
		
		IO.println("managerId:- "+managerId);
		IO.println("managerName:- "+managerName);
		IO.println("basicSalary:- "+basicSalary);
		IO.println("HRAPer:- "+HRAPer);
		IO.println("DAPer:- "+DAPer);
		IO.println("projectAllowance:- "+projectAllowance);
		double total=basicSalary +HRAPer +DAPer + projectAllowance;
		IO.println("Gross salary is:- "+total);
	}
	public double calculateGrossSalary() 
	{
		double grossSalary=basicSalary +HRAPer +DAPer + projectAllowance;
		return grossSalary;
	}
	

}
