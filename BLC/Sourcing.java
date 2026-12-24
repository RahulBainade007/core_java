package BLC;

public class Sourcing
{
private int SourceId;
private String SourcaName;
private double basicSalary;
private double HRAPer;
private double DAPer;
private double enrollmentTarget;
private int enrollmentReached;
private double perkPerEnrollment;


public Sourcing(int sourceId, String SourcaName, double basicSalary, double hRAPer, double dAPer,
		double enrollmentTarget, int enrollmentReached, double perkPerEnrollment)
{
	super();
	this.SourceId = sourceId;
	this.SourcaName = SourcaName;
	this.basicSalary = basicSalary;
	this.HRAPer = hRAPer;
	this.DAPer = dAPer;
	this.enrollmentTarget = enrollmentTarget;
	this.enrollmentReached = enrollmentReached;
	this.perkPerEnrollment = perkPerEnrollment;
}
public void displayinfro() {
	
	IO.println("employeeId:- "+SourceId);
	IO.println("employeeName:- "+SourcaName);
	IO.println("basicSalary:- "+basicSalary);
	IO.println("HRAPer:- "+HRAPer);
	IO.println("DAPer:- "+DAPer);
	IO.println("enrollmentTarget:- "+enrollmentTarget);
	IO.println("enrollmentReached:- "+enrollmentReached);
	IO.println("perkPerEnrollment:- "+perkPerEnrollment);
	double total=basicSalary +HRAPer +DAPer +(((enrollmentReached/enrollmentTarget)*100)*perkPerEnrollment);
	IO.println("Gross salary is:- "+total);
	
}
public double calculateGrossSalary() 
{
	double grossSalary=basicSalary +HRAPer +DAPer +(((enrollmentReached/enrollmentTarget)*100)*perkPerEnrollment);
	return grossSalary;
}


}
