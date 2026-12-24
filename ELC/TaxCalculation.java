package ELC;

import BLC.Dog;
import BLC.Employee;
import BLC.Manager;
import BLC.Sourcing;
import BLC.Trainer;
import BLC.TaxUtil;

public class TaxCalculation {

	public static void main(String[] args) {
		
		IO.println("Employee");
		IO.println("Manager");
		IO.println("Trainer");
		IO.println("Sourcing");
		
	int choice=Integer.parseInt(IO.readln("Enter which employee salary you want:- "));

	
	switch(choice)
	{
	case 1-> {
		      int employeeId=Integer.parseInt(IO.readln("enter employeeId:-"));
		      String employeeName=IO.readln("enter employeeName:-");
		      double basicSalary=Double.parseDouble(IO.readln("enter basicSalary:-"));
		      double HRAPer =Double.parseDouble(IO.readln("enter HRAPer:-"));
		      double DAPer =Double.parseDouble(IO.readln("enter DAPer:-"));
		      
	      Employee emp=new Employee(employeeId,employeeName,basicSalary,HRAPer,DAPer);
	      emp.displayinfo();
	      IO.println("TAX on salary is:- "+TaxUtil.calculateTax(emp));
	     
		      
		      }
	case 2->{
	      int managerId=Integer.parseInt(IO.readln("enter employeeId:-"));
	      String managerName=IO.readln("enter employeeName:-");
	      double basicSalary=Double.parseDouble(IO.readln("enter basicSalary:-"));
	      double HRAPer =Double.parseDouble(IO.readln("enter HRAPer:-"));
	      double DAPer =Double.parseDouble(IO.readln("enter DAPer:-"));
	      double projectAllowance =Double.parseDouble(IO.readln("enter projectAllowance:-"));
	      
	      
    Manager m=new Manager(managerId,managerName,basicSalary,HRAPer,DAPer,projectAllowance);	 
    m.displayinfo();
    IO.println("TAX on salary is:- "+TaxUtil.calculateTax(m));
	      }
	case 3->{
	      int trainerId=Integer.parseInt(IO.readln("enter employeeId:-"));
	      String TrainerName=IO.readln("enter employeeName:-");
	      double basicSalary=Double.parseDouble(IO.readln("enter basicSalary:-"));
	      double HRAPer =Double.parseDouble(IO.readln("enter HRAPer:-"));
	      double DAPer =Double.parseDouble(IO.readln("enter DAPer:-"));
	      int batchCount=Integer.parseInt(IO.readln("enter batchCount:-"));
	      double perkPerBatch =Double.parseDouble(IO.readln("enter perkPerBatch:-"));
	      
	      Trainer t=new Trainer(trainerId,TrainerName,basicSalary,HRAPer,DAPer,batchCount,perkPerBatch);
	      t.displayinfo();
	      IO.println("TAX on salary is:- "+TaxUtil.calculateTax(t));
	      
	      }
	case 4->{
	      int SourceId=Integer.parseInt(IO.readln("enter employeeId:-"));
	      String SourcaName=IO.readln("enter employeeName:-");
	      double basicSalary=Double.parseDouble(IO.readln("enter basicSalary:-"));
	      double HRAPer =Double.parseDouble(IO.readln("enter HRAPer:-"));
	      double DAPer =Double.parseDouble(IO.readln("enter DAPer:-"));
	      double enrollmentTarget =Double.parseDouble(IO.readln("enter enrollmentTarget:-"));
	      int enrollmentReached=Integer.parseInt(IO.readln("enter enrollmentReached:-"));
	      double perkPerEnrollment =Double.parseDouble(IO.readln("enter perkPerEnrollment:-"));
	      
	      Sourcing s = new Sourcing (SourceId,SourcaName,basicSalary,HRAPer,DAPer,enrollmentTarget,enrollmentReached,perkPerEnrollment);
	      s.displayinfro();
	      IO.println("TAX on salary is:- "+TaxUtil.calculateTax(s));
	      
	      
	      }
	default->IO.print("invalid input");
	}
	
	}

}
