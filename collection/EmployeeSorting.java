package collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class EmployeeSorting {

	public static void main(String[] args) {
 int n=Integer.parseInt(IO.readln());
	     
	     ArrayList<Employee> Employeelist=new ArrayList<Employee>();
	     
	     for(int i=0;i<n;i++)
	     {
	    
	    	 int employeeid=Integer.parseInt(IO.readln());
	    	 String name=IO.readln();
	    	 
	        Employee e=new Employee(employeeid, name);
	        Employeelist.add(e);
	     }
	     
	     //Comparator<T>
	     //Collections.sort(Employeelist);
	     
	     for (Employee employee : Employeelist) 
	     {
	    	 employee.display();	
		}

	}

}
