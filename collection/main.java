package collection;
import java.util.*;

import Array.EmployeeArrayDemo;

public class main
{
    public static void main(String [] args)
    {
    	Hashtable<Integer,Employee> employeeHashtable=new Hashtable<Integer, Employee>();
    	
    	int num=Integer.parseInt(IO.readln());
    	
    	for(int i=0;i<num;i++)
    	{
    		int id=Integer.parseInt(IO.readln());
    		String name=IO.readln();
    		double salary=Double.parseDouble(IO.readln());
    		Employee e=new Employee(id,name,salary);
    		employeeHashtable.put(id,e);
    	}
    	
     {
			
		}

    }
}


class Employee 
{
   private	 int id;
   private	 String name;
   private	 double salary;
   private	double netSalary;
   
   public Employee(int id, String name, double salary) {
	super();
	this.id = id;
	this.name = name;
	this.salary = salary;
	this.netSalary = netSalary;
   }
   
   public double CalculateNetsalary()
   {
	   return salary+(salary*0.10);
   }

   @Override
   public String toString() {
	return "Employee ID:" + id + ", Name: " + name +", Net Salary:" + netSalary;
   }
   
   

    
}
