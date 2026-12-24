package BLC;

public class Trainer {

	
	private int trainerId;
	private String TrainerName;
	private double basicSalary;
	private double HRAPer;
	private double DAPer;
	private int batchCount;
	private double perkPerBatch;
	
	
	public Trainer(int trainerId, String trainerName, double basicSalary, double hRAPer, double dAPer, int batchCount,
			double perkPerBatch) 
	{
		super();
		this.trainerId = trainerId;
		TrainerName = trainerName;
		this.basicSalary = basicSalary;
		HRAPer = hRAPer;
		DAPer = dAPer;
		this.batchCount = batchCount;
		this.perkPerBatch = perkPerBatch;
	}
	
public void displayinfo() {
		
		IO.println("trainerId:- "+trainerId);
		IO.println("TrainerName:- "+TrainerName);
		IO.println("basicSalary:- "+basicSalary);
		IO.println("HRAPer:- "+HRAPer);
		IO.println("DAPer:- "+DAPer);
		IO.println("batchCount:- "+batchCount);
		IO.println("perkPerBatch:- "+perkPerBatch);
		double total= basicSalary +HRAPer +DAPer +(batchCount * perkPerBatch);
		IO.println("Gross salary is:- "+total);
	}
public double calculateGrossSalary() 
{
	double grossSalary=basicSalary +HRAPer +DAPer +(batchCount * perkPerBatch);

	return grossSalary;
}
	
}
